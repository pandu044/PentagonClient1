package com.kamu.hackclient.modul.render;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class Tracers extends Module {
    public Tracers() { super("Tracers", "Render"); }

    @Override
    public void onRender(MatrixStack ms, VertexConsumerProvider consumers, float tickDelta, Matrix4f proj) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        VertexConsumer vc = consumers.getBuffer(RenderLayer.getLines());
        Matrix4f mat = ms.peek().getPositionMatrix();

        for (PlayerEntity t : mc.world.getPlayers()) {
            if (t == mc.player) continue;

            float x2 = (float)(t.getX() - cam.x);
            float y2 = (float)(t.getY() + t.getHeight()/2.0 - cam.y);
            float z2 = (float)(t.getZ() - cam.z);

            vc.vertex(mat, 0f, 0f, 0f).color(0f, 1f, 1f, 1f).normal(0, 0, 1);
            vc.vertex(mat, x2, y2, z2).color(0f, 1f, 1f, 1f).normal(0, 0, 1);
        }
    }
}
