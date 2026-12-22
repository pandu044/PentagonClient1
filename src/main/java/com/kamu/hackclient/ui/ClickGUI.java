package com.kamu.hackclient.ui;

import com.kamu.hackclient.HackClient;
import com.kamu.hackclient.modul.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class ClickGUI extends Screen {
    private final List<String> categories = List.of("Combat", "Movement", "Render", "Player");

    public ClickGUI() { super(Text.literal("ClickGUI")); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.renderBackground(ctx, mouseX, mouseY, delta);

        int x = 20;
        for (String cat : categories) {
            int y = 20;
            int w = 100;
            List<Module> mods = HackClient.moduleManager.getByCategory(cat);
            int h = 20 + mods.size() * 14;

            ctx.fill(x, y, x + w, y + h, 0xAA000000);
            ctx.drawText(textRenderer, cat, x + 4, y + 4, 0xFFFFFF, false);

            int itemY = y + 20;
            for (Module m : mods) {
                int color = m.isEnabled() ? 0x55FF55 : 0xAAAAAA;
                ctx.drawText(textRenderer, m.getName(), x + 8, itemY, color, false);
                itemY += 14;
            }
            x += w + 10;
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int x = 20;
        for (String cat : categories) {
            int y = 20;
            int w = 100;
            List<Module> mods = HackClient.moduleManager.getByCategory(cat);
            int itemY = y + 20;
            for (Module m : mods) {
                if (mx >= x + 8 && mx <= x + w - 8 && my >= itemY && my < itemY + 14) {
                    m.toggle();
                    return true;
                }
                itemY += 14;
            }
            x += w + 10;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
