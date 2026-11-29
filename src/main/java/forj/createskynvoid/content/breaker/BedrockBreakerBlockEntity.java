package forj.createskynvoid.content.breaker;

import com.simibubi.create.content.kinetics.drill.DrillBlock;
import com.simibubi.create.content.kinetics.drill.DrillBlockEntity;
import forj.createskynvoid.Config;
import forj.createskynvoid.registry.ModBlockEntityTypes;
import forj.createskynvoid.registry.ModItems;
import forj.createskynvoid.registry.ModTags;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class BedrockBreakerBlockEntity extends DrillBlockEntity {

    public BedrockBreakerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.BEDROCK_BREAKER.get(), pos, state);
    }

    @Override
    protected boolean shouldRun() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || level.isClientSide)
            return;
        tickBreaker();
    }

    private void tickBreaker() {
        breakingPos = getBreakingPos();
        BlockState state = level.getBlockState(breakingPos);
        float rpm = Math.abs(getSpeed());

        if (rpm < Config.BREAKER_MIN_SPEED.get() || !state.is(ModTags.BEDROCK_BREAKABLE)) {
            if (destroyProgress != 0) {
                destroyProgress = 0;
                ticksUntilNextProgress = 0;
                level.destroyBlockProgress(breakerId, breakingPos, -1);
            }
            return;
        }

        if (ticksUntilNextProgress > 0) {
            ticksUntilNextProgress--;
            return;
        }

        destroyProgress++;
        level.playSound(null, worldPosition, state.getSoundType().getHitSound(),
                SoundSource.BLOCKS, .25f, 1);

        if (destroyProgress >= 10) {
            level.destroyBlockProgress(breakerId, breakingPos, -1);
            destroyProgress = 0;
            ticksUntilNextProgress = 0;
            onBlockBroken(state);
            return;
        }

        ticksUntilNextProgress = BreakerTiming.stageInterval(rpm);
        level.destroyBlockProgress(breakerId, breakingPos, destroyProgress);
    }

    @Override
    public void onBlockBroken(BlockState stateToBreak) {
        BlockPos pos = breakingPos;
        level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(stateToBreak));
        level.removeBlock(pos, false);

        if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS))
            return;
        if (level.restoringBlockSnapshots)
            return;

        if (level.random.nextFloat() > Config.DROP_FRAGMENT_CHANCE_1.get())
            exportDrop(new ItemStack(ModItems.BEDROCK_FRAGMENT.get()));
        if (level.random.nextFloat() > Config.DROP_FRAGMENT_CHANCE_2.get())
            exportDrop(new ItemStack(ModItems.BEDROCK_FRAGMENT.get()));
    }

    private void exportDrop(ItemStack stack) {
        Direction facing = getBlockState().getValue(DrillBlock.FACING);
        Vec3 c = VecHelper.getCenterOf(worldPosition.relative(facing));
        ItemEntity entity = new ItemEntity(level, c.x, c.y, c.z, stack);
        entity.setDefaultPickUpDelay();
        entity.setDeltaMovement(0, 0, 0);
        level.addFreshEntity(entity);
    }
}