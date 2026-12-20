
package com.totemclick;

import com.totemclick.mixin.HandledScreenAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class TotemClickClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (!(screen instanceof InventoryScreen hs)) return;
            ScreenMouseEvents.allowMouseClick(screen).register((s, mouseX, mouseY, button) -> {
                if (button != 0 || Screen.hasShiftDown()) return true;
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc.player == null || mc.interactionManager == null) return true;
                if (!hs.getScreenHandler().getCursorStack().isEmpty()) return true;

                Slot slot = ((HandledScreenAccessor) hs).totemclick$getSlotAt(mouseX, mouseY);
                if (slot == null || slot.inventory != mc.player.getInventory()) return true;

                int idx = slot.getIndex();
                if (idx < 9 || idx > 35) return true;
                if (!slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) return true 
                                    if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                    mc.interactionManager.clickSlot(hs.getScreenHandler().syncId, slot.id, 0,
                            SlotActionType.QUICK_MOVE, mc.player);
                    return false;
                }
                mc.interactionManager.clickSlot(hs.getScreenHandler().syncId, slot.id, 40,
                        SlotActionType.SWAP, mc.player);
                return false;
            });
        });
    }
}
