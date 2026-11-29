package forj.createskynvoid.registry;

import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.content.breaker.BedrockBreakerBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntityTypes {
    private static final DeferredRegister<BlockEntityType<?>> REGISTER =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, CreateSkynVoid.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BedrockBreakerBlockEntity>> BEDROCK_BREAKER =
            REGISTER.register("bedrock_breaker", () -> BlockEntityType.Builder
                    .of(BedrockBreakerBlockEntity::new, ModBlocks.BEDROCK_BREAKER.get())
                    .build(null));

    public static void register(IEventBus bus) { REGISTER.register(bus); }
}