package com.kamu.hackclient.modul.movement;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;

public class Speed extends Module {
    public Speed() { super("Speed", "Movement"); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        var v = mc.player.getVelocity();
        double speed = Math.sqrt(v.x * v.x + v.z * v.z);
        if (speed > 0.01 && mc.player.isOnGround()) {
            double factor = 1.5;
            mc.player.setVelocity(v.x * factor, v.y, v.z * factor);
        }
    }
}
