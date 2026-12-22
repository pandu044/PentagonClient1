package com.kamu.hackclient.modul.render;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class ESP extends Module {
    public ESP() { super("ESP", "Render"); }

    @Override
    public void onRender(MatrixStack ms, VertexConsumerProvider consumers, float tickDelta, Matrix4f proj) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        VertexConsumer vc = consumers.getBuffer(RenderLayer.getLines());

        for (PlayerEntity t : mc.world.getPlayers()) {
            if (t == mc.player) continue;
            if (mc.player.distanceTo(t) > 200) continue;

            Box b = t.getBoundingBox().expand(0.1);
            WorldRenderer.drawBox(
                ms, vc,
                b.minX - cam.x, b.minY - cam.y, b.minZ - cam.z,
                b.maxX - cam.x, b.maxY - cam.y, b.maxZ - cam.z,
                1f, 0f, 0f, 1f
            );
        }
    }
}
