package forj.createskynvoid.client;

import forj.createskynvoid.registry.ModBlockEntityTypes;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ModRenderers {
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                ModBlockEntityTypes.BEDROCK_BREAKER.get(),
                BedrockBreakerRenderer::new);
    }
}