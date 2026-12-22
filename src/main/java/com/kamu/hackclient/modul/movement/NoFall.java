package com.kamu.hackclient.modul.movement;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;

public class NoFall extends Module {
    public NoFall() { super("NoFall", "Movement"); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) mc.player.fallDistance = 0;
    }
}
