package net.giantboss;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.ZombieEntity;

public class GiantBossClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(GiantBossMod.MEGA_ZOMBIE, MegaZombieRenderer::new);
    }

    public static class MegaZombieRenderer extends ZombieEntityRenderer {
        private static final float SCALE = 6.0f;

        public MegaZombieRenderer(EntityRendererFactory.Context context) {
            super(context);
            this.shadowRadius = 2.0f;
        }

        @Override
        protected void scale(ZombieEntity entity, MatrixStack matrices, float amount) {
            matrices.scale(SCALE, SCALE, SCALE);
        }
    }
}
