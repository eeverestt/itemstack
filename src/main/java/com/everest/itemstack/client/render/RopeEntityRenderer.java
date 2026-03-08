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
            Identifier.of("itemstack", "textures/entity/rope.png");

    @Override
    public void render(RopeEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertices, int light) {

        BlockPos startPos = entity.getStart();
        BlockPos endPos = entity.getEnd();

        if (startPos.equals(BlockPos.ORIGIN) || endPos.equals(BlockPos.ORIGIN)) return;

        Vec3d start = Vec3d.ofCenter(startPos);
        Vec3d end = Vec3d.ofCenter(endPos);
        Vec3d entityPos = entity.getPos();

        Vec3d diff = end.subtract(start);
        double length = diff.length();

        int segments = (int)(length * 6);

        VertexConsumer buffer = vertices.getBuffer(RenderLayer.getEntityCutout(TEXTURE));

        matrices.push();
        MatrixStack.Entry entry = matrices.peek();

        float halfWidth = 0.25f;
        float halfHeight = 0.25f;

        for (int i = 0; i < segments; i++) {
            double t1 = (double)i / segments;
            double t2 = (double)(i + 1) / segments;
            Vec3d p1 = start.lerp(end, t1).subtract(entityPos);
            Vec3d p2 = start.lerp(end, t2).subtract(entityPos);
            float v1 = i;
            float v2 = i + 1;

            drawFlatQuad(buffer, entry, p1, p2, halfWidth, halfHeight, light, v1, v2, false);
            drawFlatQuad(buffer, entry, p1, p2, halfWidth, halfHeight, light, v1, v2, true); // rotated 90°
        }

        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertices, light);
    }

    private void drawFlatQuad(VertexConsumer buffer, MatrixStack.Entry entry,
                              Vec3d p1, Vec3d p2,
                              float hw, float hh,
                              int light,
                              float v1, float v2,
                              boolean rotate90) {

        float uStart = 0.4375f;
        float uEnd = 0.5625f;

        float x1a = rotate90 ? -hw : 0;
        float z1a = rotate90 ? 0 : -hw;
        float x1b = rotate90 ? hw : 0;
        float z1b = rotate90 ? 0 : hw;
        float x2a = x1b;
        float z2a = z1b;
        float x2b = x1a;
        float z2b = z1a;

        buffer.vertex(entry.getPositionMatrix(), (float)p1.x + x1a, (float)p1.y - hh, (float)p1.z + z1a)
                .color(255,255,255,255).texture(uStart, v1)
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
        buffer.vertex(entry.getPositionMatrix(), (float)p1.x + x1b, (float)p1.y - hh, (float)p1.z + z1b)
                .color(255,255,255,255).texture(uEnd, v1)
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
        buffer.vertex(entry.getPositionMatrix(), (float)p2.x + x2a, (float)p2.y + hh, (float)p2.z + z2a)
                .color(255,255,255,255).texture(uEnd, v2)
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
        buffer.vertex(entry.getPositionMatrix(), (float)p2.x + x2b, (float)p2.y + hh, (float)p2.z + z2b)
                .color(255,255,255,255).texture(uStart, v2)
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry,0,1,0);
    }

    @Override
    public Identifier getTexture(RopeEntity entity) {
        return TEXTURE;
    }
}
