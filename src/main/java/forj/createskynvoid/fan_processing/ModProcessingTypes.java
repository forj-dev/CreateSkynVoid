package forj.createskynvoid.fan_processing;

import com.simibubi.create.api.registry.CreateBuiltInRegistries;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import forj.createskynvoid.CreateSkynVoid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@SuppressWarnings("unused")
public class ModProcessingTypes {
    public static final DeferredRegister<FanProcessingType> FAN_PROCESSING_TYPES =
            DeferredRegister.create(CreateBuiltInRegistries.FAN_PROCESSING_TYPE, CreateSkynVoid.MODID);

    public static final DeferredHolder<FanProcessingType, SkyProcessingType> SKY_PROCESSING =
            FAN_PROCESSING_TYPES.register("sky_processing", SkyProcessingType::new);
    public static final DeferredHolder<FanProcessingType, VoidProcessingType> VOID_PROCESSING =
            FAN_PROCESSING_TYPES.register("void_processing", VoidProcessingType::new);

    public static void init(IEventBus bus) {
        FAN_PROCESSING_TYPES.register(bus);
    }
}
