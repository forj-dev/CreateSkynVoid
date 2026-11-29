package forj.createskynvoid.recipe;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeParams;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.*;
import java.util.function.Supplier;

public class DimProcessingRecipeParams extends ProcessingRecipeParams {
    public Set<ResourceKey<Level>> allowedDims;
    public static MapCodec<DimProcessingRecipeParams> CODEC = dimCodec(DimProcessingRecipeParams::new);
    public static StreamCodec<RegistryFriendlyByteBuf, DimProcessingRecipeParams> STREAM_CODEC = dimStreamCodec(DimProcessingRecipeParams::new);

    private static final ResourceKey<Registry<Level>> DIM_REG_KEY = Registries.DIMENSION;
    private static final StreamCodec<ByteBuf, ResourceKey<Level>> DIM_KEY_RAW_CODEC = ResourceKey.streamCodec(DIM_REG_KEY);
    private static final StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Level>> DIM_KEY_CODEC = DIM_KEY_RAW_CODEC.cast();

    public DimProcessingRecipeParams() {
        super();
        this.allowedDims = new LinkedHashSet<>();
    }

    public boolean isDimensionAllowed(Level level) {
        if (this.allowedDims.isEmpty()) return true;
        return this.allowedDims.contains(level.dimension());
    }

    protected static <P extends DimProcessingRecipeParams> MapCodec<P> dimCodec(Supplier<P> factory) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.either(SizedFluidIngredient.FLAT_CODEC, Ingredient.CODEC).listOf()
                        .fieldOf("ingredients")
                        .forGetter(p -> {
                            List<Either<SizedFluidIngredient, Ingredient>> list = new ArrayList<>();
                            p.fluidIngredients.forEach(f -> list.add(Either.left(f)));
                            p.ingredients.forEach(i -> list.add(Either.right(i)));
                            return list;
                        }),
                Codec.either(FluidStack.CODEC, ProcessingOutput.CODEC_NEW).listOf()
                        .fieldOf("results")
                        .forGetter(p -> {
                            List<Either<FluidStack, ProcessingOutput>> list = new ArrayList<>();
                            p.fluidResults.forEach(f -> list.add(Either.left(f)));
                            p.results.forEach(r -> list.add(Either.right(r)));
                            return list;
                        }),
                Codec.INT.optionalFieldOf("processing_time", 0)
                        .forGetter(p -> p.processingDuration),
                HeatCondition.CODEC.optionalFieldOf("heat_requirement", HeatCondition.NONE)
                        .forGetter(p -> p.requiredHeat),
                ResourceKey.codec(Registries.DIMENSION).listOf()
                        .optionalFieldOf("dimensions", List.of())
                        .forGetter(p -> List.copyOf(p.allowedDims))
        ).apply(instance, (ingredientsRaw, resultsRaw, processingDuration, requiredHeat, dimList) -> {
            P params = factory.get();
            params.ingredients.clear();
            params.fluidIngredients.clear();
            params.results.clear();
            params.fluidResults.clear();

            ingredientsRaw.forEach(either -> either
                    .ifRight(params.ingredients::add)
                    .ifLeft(params.fluidIngredients::add));
            resultsRaw.forEach(either -> either
                    .ifRight(params.results::add)
                    .ifLeft(params.fluidResults::add));

            params.processingDuration = processingDuration;
            params.requiredHeat = requiredHeat;
            params.allowedDims = Set.copyOf(dimList);
            return params;
        }));
    }

    protected static <P extends DimProcessingRecipeParams> StreamCodec<RegistryFriendlyByteBuf, P> dimStreamCodec(Supplier<P> factory) {
        return StreamCodec.of(
                (buffer, params) -> params.encode(buffer),
                buffer -> {
                    P params = factory.get();
                    params.decode(buffer);
                    return params;
                }
        );
    }

    @Override
    protected void encode(RegistryFriendlyByteBuf buffer) {
        super.encode(buffer);
        ByteBufCodecs.VAR_INT.encode(buffer, allowedDims.size());
        for (ResourceKey<Level> dimKey : allowedDims) {
            DIM_KEY_CODEC.encode(buffer, dimKey);
        }
    }

    @Override
    protected void decode(RegistryFriendlyByteBuf buffer) {
        super.decode(buffer);
        int size = ByteBufCodecs.VAR_INT.decode(buffer);
        List<ResourceKey<Level>> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(DIM_KEY_CODEC.decode(buffer));
        }
        allowedDims = Set.copyOf(list);
    }

    public Set<ResourceKey<Level>> getAllowedDims() {
        return Collections.unmodifiableSet(allowedDims);
    }
    public int getProcessingTime() { return processingDuration; }
    public List<Ingredient> getItemIngredients() { return ingredients; }
    public List<ProcessingOutput> getOutputs() { return results; }
}
