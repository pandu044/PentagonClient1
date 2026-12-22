package com.kamu.hackclient.modul.player;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;

public class FastPlace extends Module {
    public FastPlace() { super("FastPlace", "Player"); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        try {
            var f = MinecraftClient.class.getDeclaredField("itemUseCooldown");
            f.setAccessible(true);
            f.setInt(mc, 0);
        } catch (Exception ignored) {}
    }
}
