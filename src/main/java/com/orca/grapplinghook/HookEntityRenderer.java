package com.orca.grapplinghook;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.RenderLayer;
import org.joml.Matrix4f;

public class HookEntityRenderer extends EntityRenderer<HookEntity> {
    private static final Identifier TEXTURE = Identifier.ofVanilla("textures/block/chain.png");

    public HookEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public void render(HookEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        Entity owner = entity.getOwner();
        if (owner == null) return;

        matrices.push();

        Vec3d hookPos = entity.getLerpedPos(tickDelta);
        Vec3d ownerPos = owner.getLerpedPos(tickDelta).add(0, owner.getStandingEyeHeight() * 0.7, 0);
        Vec3d diff = ownerPos.subtract(hookPos);

        renderChain(matrices, vertexConsumers, light, diff);

        matrices.pop();

        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    private void renderChain(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, Vec3d diff) {
        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getLeash());
        Matrix4f matrix = matrices.peek().getPositionMatrix();

        float distance = (float) diff.length();
        int segments = Math.max(1, (int) (distance * 4));

        float dx = (float) diff.x / segments;
        float dy = (float) diff.y / segments;
        float dz = (float) diff.z / segments;

        for (int i = 0; i < segments; i++) {
            float x1 = dx * i;
            float y1 = dy * i;
            float z1 = dz * i;
            float x2 = dx * (i + 1);
            float y2 = dy * (i + 1);
            float z2 = dz * (i + 1);

            float brightness = (i % 2 == 0) ? 0.35f : 0.5f;
            renderChainSegment(vertexConsumer, matrix, x1, y1, z1, x2, y2, z2, brightness, light);
        }
    }

    private void renderChainSegment(VertexConsumer consumer, Matrix4f matrix,
                                     float x1, float y1, float z1, float x2, float y2, float z2,
                                     float brightness, int light) {
        float width = 0.025f;

        consumer.vertex(matrix, x1 - width, y1, z1).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x2 - width, y2, z2).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x2 + width, y2, z2).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x1 + width, y1, z1).color(brightness, brightness, brightness, 1.0f).light(light);

        consumer.vertex(matrix, x1, y1 - width, z1).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x2, y2 - width, z2).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x2, y2 + width, z2).color(brightness, brightness, brightness, 1.0f).light(light);
        consumer.vertex(matrix, x1, y1 + width, z1).color(brightness, brightness, brightness, 1.0f).light(light);
    }

    @Override
    public Identifier getTexture(HookEntity entity) {
        return TEXTURE;
    }
}
