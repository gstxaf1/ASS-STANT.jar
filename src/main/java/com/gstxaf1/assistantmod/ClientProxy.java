package com.gstxaf1.assistantmod;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
public class ClientProxy extends CommonProxy {
    @Override public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(AssistantCreature.class, manager -> new RenderAssistantCreature(manager));
    }
    private static class RenderAssistantCreature extends RenderBiped<AssistantCreature> {
        private static final ResourceLocation TEXTURE = new ResourceLocation("minecraft", "textures/entity/zombie/zombie.png");
        RenderAssistantCreature(RenderManager manager) { super(manager, new ModelZombie(), 0.5F); }
        @Override protected ResourceLocation getEntityTexture(AssistantCreature entity) {
            return entity.getVariant() >= 20
                ? new ResourceLocation("minecraft", "textures/entity/zombie/husk.png")
                : TEXTURE;
        }
    }
}
