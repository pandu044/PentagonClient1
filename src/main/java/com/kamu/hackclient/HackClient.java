package com.kamu.hackclient;

import com.kamu.hackclient.modul.ModuleManager;
import com.kamu.hackclient.ui.ClickGUI;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;

public class HackClient implements ClientModInitializer {
    public static final String NAME = "HackClient";
    public static final String VERSION = "1.0.0";
    public static ModuleManager moduleManager;
    public static KeyBinding guiKey;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();

        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.hackclient.gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.hackclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (guiKey.wasPressed()) client.setScreen(new ClickGUI());
            moduleManager.onTick();
        });

        WorldRenderEvents.AFTER_ENTITIES.register(ctx -> {
            MatrixStack ms = ctx.matrixStack();
            if (ms == null) return;
            Matrix4f proj = ctx.projectionMatrix();
            float tickDelta = MinecraftClient.getInstance().getTickDelta();
            ms.push();
            moduleManager.onRender(ms, ctx.consumers(), tickDelta, proj);
            ms.pop();
        });
    }
}
