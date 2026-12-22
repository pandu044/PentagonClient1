package com.kamu.hackclient.modul.player;

import com.kamu.hackclient.modul.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {
    private int cooldown = 0;

    public AutoTotem() { super("AutoTotem", "Player"); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (--cooldown > 0) return;

        var offhand = mc.player.getOffHandStack();
        if (offhand.isOf(Items.TOTEM_OF_UNDYING)) return;

        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                int slot = i < 9 ? i + 36 : i;
                mc.interactionManager.clickSlot(
                    mc.player.playerScreenHandler.syncId,
                    slot, 0, SlotActionType.SWAP, mc.player
                );
                cooldown = 5;
                return;
            }
        }
    }
}
