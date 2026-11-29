package forj.createskynvoid.content.breaker;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.kinetics.drill.DrillMovementBehaviour;
import forj.createskynvoid.Config;
import forj.createskynvoid.registry.ModItems;
import forj.createskynvoid.registry.ModTags;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class BedrockBreakerMovementBehaviour extends DrillMovementBehaviour {

    @Override
    public boolean canBreak(Level world, BlockPos breakingPos, BlockState state) {
        return state.is(ModTags.BEDROCK_BREAKABLE);
    }

    @Override
    protected void destroyBlock(MovementContext context, BlockPos pos) {
        Level world = context.world;
        BlockState state = world.getBlockState(pos);
        world.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
        world.removeBlock(pos, false);
        if (context.world.random.nextFloat() > Config.DROP_FRAGMENT_CHANCE_1.get())
            collectOrDropItem(context, new ItemStack(ModItems.BEDROCK_FRAGMENT.get()));
        if (context.world.random.nextFloat() > Config.DROP_FRAGMENT_CHANCE_2.get())
            collectOrDropItem(context, new ItemStack(ModItems.BEDROCK_FRAGMENT.get()));
    }

    @Override
    public void tickBreaker(MovementContext context) {
        CompoundTag data = context.data;
        if (context.world.isClientSide)
            return;
        if (!data.contains("BreakingPos")) {
            context.stall = false;
            return;
        }
        if (context.relativeMotion.equals(Vec3.ZERO)) {
            context.stall = false;
            return;
        }

        Level world = context.world;
        BlockPos pos = NBTHelper.readBlockPos(data, "BreakingPos");
        BlockState state = world.getBlockState(pos);
        int id = data.getInt("BreakerId");
        float speed = Math.abs(context.getAnimationSpeed());

        if (!state.is(ModTags.BEDROCK_BREAKABLE) || speed < Config.BREAKER_MIN_SPEED.get()) {
            if (data.contains("Progress")) {
                data.remove("Progress");
                data.remove("TicksUntilNextProgress");
                data.remove("BreakingPos");
                world.destroyBlockProgress(id, pos, -1);
            }
            context.stall = false;
            return;
        }

        int ticks = data.getInt("TicksUntilNextProgress");
        if (ticks > 0) {
            data.putInt("TicksUntilNextProgress", ticks - 1);
            context.stall = true;
            return;
        }

        int progress = data.getInt("Progress") + 1;
        world.playSound(null, pos, state.getSoundType(world, pos, null).getHitSound(),
                SoundSource.NEUTRAL, .25f, 1);

        if (progress >= 10) {
            world.destroyBlockProgress(id, pos, -1);
            context.stall = false;
            destroyBlock(context, pos);
            onBlockBroken(context, pos, state);
            data.remove("Progress");
            data.remove("TicksUntilNextProgress");
            data.remove("BreakingPos");
            return;
        }

        data.putInt("Progress", progress);
        data.putInt("TicksUntilNextProgress", BreakerTiming.stageInterval(speed));
        world.destroyBlockProgress(id, pos, progress);
        context.stall = true;
    }
}