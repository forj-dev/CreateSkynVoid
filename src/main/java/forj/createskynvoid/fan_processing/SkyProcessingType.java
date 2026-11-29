package forj.createskynvoid.fan_processing;

import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import com.simibubi.create.foundation.recipe.RecipeApplier;
import forj.createskynvoid.Config;
import forj.createskynvoid.recipe.ModRecipeTypes;
import net.createmod.catnip.theme.Color;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

public class SkyProcessingType implements FanProcessingType {
    @Override
    public boolean isValidAt(Level level, BlockPos pos) {
        return pos.getY() >= level.getMaxBuildHeight() + Config.SKY_EXCESS.get();
    }

    @Override
    public int getPriority() {
        return 0;
    }

    @Override
    public boolean canProcess(ItemStack stack, Level level) {
        return ModRecipeTypes.SKY_PROCESSING.find(new SingleRecipeInput(stack), level)
                .isPresent();
    }

    @Override
    public @Nullable List<ItemStack> process(ItemStack stack, Level level) {
        return ModRecipeTypes.SKY_PROCESSING.find(new SingleRecipeInput(stack), level)
                .map(RecipeHolder::value)
                .map(r -> RecipeApplier.applyRecipeOn(level, stack, r, true))
                .orElse(null);
    }

    @Override
    public void spawnProcessingParticles(Level level, Vec3 pos) {
        if (level.random.nextInt(8) != 0)
            return;
        Vector3f color = new Color(0x77EEFF).asVectorF();
        level.addParticle(new DustParticleOptions(color, 1), pos.x + (level.random.nextFloat() - .5f) * .5f,
                pos.y + .5f, pos.z + (level.random.nextFloat() - .5f) * .5f, 0, 1 / 8f, 0);
        level.addParticle(ParticleTypes.SNEEZE, pos.x + (level.random.nextFloat() - .5f) * .5f, pos.y + .5f,
                pos.z + (level.random.nextFloat() - .5f) * .5f, 0, 1 / 8f, 0);
    }

    @Override
    public void morphAirFlow(AirFlowParticleAccess particleAccess, RandomSource random) {
        particleAccess.setColor(Color.mixColors(0x55EEFF, 0x77FFFF, random.nextFloat()));
        particleAccess.setAlpha(0.3f* random.nextFloat()+0.7f);
        if (random.nextFloat() < 1 / 64f)
            particleAccess.spawnExtraParticle(ParticleTypes.CLOUD, .125f);
        if (random.nextFloat() < 1 / 64f)
            particleAccess.spawnExtraParticle(ParticleTypes.SMALL_GUST, .125f);
    }

    @Override
    public void affectEntity(Entity entity, Level level) {
        if (level.isClientSide) return;

        if (!(entity instanceof LivingEntity livingEntity)) return;

        livingEntity.setAirSupply(livingEntity.getMaxAirSupply());
    }
}
