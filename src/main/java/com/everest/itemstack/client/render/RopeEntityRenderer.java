package com.everest.itemstack.client.render;

import com.everest.itemstack.entity.RopeEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class RopeEntityRenderer extends EntityRenderer<RopeEntity> {
    public RopeEntityRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    private static final Identifier TEXTURE =
            Identifier.of("itemstack", "textures/entity/img.png");

    @Override
    public void render(RopeEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        BlockPos startPos = entity.getStart();
        BlockPos endPos = entity.getEnd();
        if (startPos.equals(BlockPos.ORIGIN) || endPos.equals(BlockPos.ORIGIN)) return;

        Vec3d start = Vec3d.ofCenter(startPos);
        Vec3d end = Vec3d.ofCenter(endPos);
        Vec3d entityPos = entity.getPos();

        Vec3d diff = end.subtract(start);
        double length = diff.length();
        int segments = (int)(length * 6);

        VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(TEXTURE));
        matrices.push();
        MatrixStack.Entry entry = matrices.peek();

        float width = 0.25f;

        for (int i = 0; i < segments; i++) {
            double t1 = (double)i / segments;
            double t2 = (double)(i + 1) / segments;

            Vec3d p1 = start.lerp(end, t1).subtract(entityPos);
            Vec3d p2 = start.lerp(end, t2).subtract(entityPos);

            float v1 = (float)i;
            float v2 = (float)(i + 1);

            float uStart = 0.4375f;
            float uEnd = 0.5625f;

            buffer.vertex(entry.getPositionMatrix(), (float)p1.x - width, (float)p1.y, (float)p1.z)
                    .color(255,255,255,255).texture(uStart, v1)
                    .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
            buffer.vertex(entry.getPositionMatrix(), (float)p1.x + width, (float)p1.y, (float)p1.z)
                    .color(255,255,255,255).texture(uEnd, v1)
                    .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
            buffer.vertex(entry.getPositionMatrix(), (float)p2.x + width, (float)p2.y, (float)p2.z)
                    .color(255,255,255,255).texture(uEnd, v2)
                    .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
            buffer.vertex(entry.getPositionMatrix(), (float)p2.x - width, (float)p2.y, (float)p2.z)
                    .color(255,255,255,255).texture(uStart, v2)
                    .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
        }

        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(RopeEntity entity) {
        return TEXTURE;
    }
}
