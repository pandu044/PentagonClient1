package com.kamu.hackclient.modul.movement;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public class Fly extends Module {
    private boolean prevNoGravity;

    public Fly() { super("Fly", "Movement"); }

    @Override
    protected void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            prevNoGravity = mc.player.isNoGravity();
            mc.player.setNoGravity(true);
        }
    }

    @Override
    protected void onDisable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) mc.player.setNoGravity(prevNoGravity);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        PlayerEntity p = mc.player;
        if (p == null) return;
        p.setNoGravity(true);
        var v = p.getVelocity();
        p.setVelocity(v.x, 0, v.z);
        if (mc.options.jumpKey.isPressed()) p.setVelocity(v.x, 0.5, v.z);
        if (mc.options.sneakKey.isPressed()) p.setVelocity(v.x, -0.5, v.z);
        p.fallDistance = 0;
    }
}
