package com.kamu.hackclient.modul.render;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;

public class Fullbright extends Module {
    private double prevGamma;

    public Fullbright() { super("Fullbright", "Render"); }

    @Override
    protected void onEnable() {
        prevGamma = MinecraftClient.getInstance().options.getGamma().getValue();
        MinecraftClient.getInstance().options.getGamma().setValue(100.0);
    }

    @Override
    protected void onDisable() {
        MinecraftClient.getInstance().options.getGamma().setValue(prevGamma);
    }
}
