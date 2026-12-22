package com.kamu.hackclient.modul;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public abstract class Module {
    private final String name;
    private final String category;
    private boolean enabled;
    private int keybind;

    public Module(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
    public void onRender(MatrixStack ms, VertexConsumerProvider consumers, float tickDelta, Matrix4f proj) {}

    public String getName() { return name; }
    public String getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getKeybind() { return keybind; }
    public void setKeybind(int k) { this.keybind = k; }
    public void setEnabled(boolean e) { enabled = e; }
}
