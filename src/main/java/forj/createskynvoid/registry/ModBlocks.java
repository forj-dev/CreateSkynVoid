package forj.createskynvoid.registry;

import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.content.breaker.BedrockBreakerBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CreateSkynVoid.MODID);

    public static final DeferredBlock<BedrockBreakerBlock> BEDROCK_BREAKER =
            BLOCKS.register("bedrock_breaker", () -> new BedrockBreakerBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                            .strength(5.0f, 1200f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERITE_BLOCK)
                            .noOcclusion()));

    public static void register(IEventBus bus) { BLOCKS.register(bus); }
}