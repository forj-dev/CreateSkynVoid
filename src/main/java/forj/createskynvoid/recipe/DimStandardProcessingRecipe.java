package forj.createskynvoid.recipe;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@SuppressWarnings("unused")
@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public abstract class DimStandardProcessingRecipe<T extends RecipeInput>
        extends ProcessingRecipe<T, DimProcessingRecipeParams> {

    public DimStandardProcessingRecipe(IRecipeTypeInfo typeInfo, DimProcessingRecipeParams params) {
        super(typeInfo, params);
    }

    @FunctionalInterface
    public interface Factory<R extends DimStandardProcessingRecipe<?>>
            extends ProcessingRecipe.Factory<DimProcessingRecipeParams, R> {
        R create(DimProcessingRecipeParams params);
    }

    public static class Builder<R extends DimStandardProcessingRecipe<?>>
            extends ProcessingRecipeBuilder<DimProcessingRecipeParams, R, Builder<R>> {

        public Builder(Factory<R> factory, ResourceLocation recipeId) {
            super(factory, recipeId);
        }

        @Override
        protected DimProcessingRecipeParams createParams() {
            return new DimProcessingRecipeParams();
        }

        @Override
        public Builder<R> self() {
            return this;
        }

        public Builder<R> allowedDimension(ResourceKey<Level> dimKey) {
            this.params.allowedDims.add(dimKey);
            return this;
        }

        public Builder<R> allowedDimensions(Collection<ResourceKey<Level>> dimKeys) {
            this.params.allowedDims.addAll(dimKeys);
            return this;
        }
    }

    public static class Serializer<R extends DimStandardProcessingRecipe<?>>
            implements RecipeSerializer<R> {

        private final Factory<R> factory;
        private final MapCodec<R> codec;
        private final StreamCodec<RegistryFriendlyByteBuf, R> streamCodec;

        public Serializer(Factory<R> factory) {
            this.factory = factory;
            this.codec = ProcessingRecipe.codec(factory, DimProcessingRecipeParams.CODEC);
            this.streamCodec = ProcessingRecipe.streamCodec(factory, DimProcessingRecipeParams.STREAM_CODEC);
        }

        @Override
        public MapCodec<R> codec() {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, R> streamCodec() {
            return streamCodec;
        }

        public Factory<R> factory() {
            return factory;
        }
    }

    protected abstract boolean ingredientMatches(T input, Level level);

    @Override
    public boolean matches(T input, Level level) {
        if (!this.params.isDimensionAllowed(level)) {
            return false;
        }
        return this.ingredientMatches(input, level);
    }

    public Set<ResourceKey<Level>> getAllowedDimensions() { return params.getAllowedDims(); }
    public int getProcessingTime() { return params.getProcessingTime(); }
    public List<Ingredient> getItemIngredients() { return params.getItemIngredients(); }
    public java.util.List<com.simibubi.create.content.processing.recipe.ProcessingOutput> getOutputs() { return params.getOutputs(); }
}