package com.example.peek;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.SlotActionType;

public class PeekScreenHandler extends GenericContainerScreenHandler {
    public PeekScreenHandler(int syncId, PlayerInventory playerInv, Inventory inv) {
        super(ScreenHandlerType.GENERIC_9X6, syncId, playerInv, inv, 6);
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        // блокируем клики по слотам-заполнителям
        if (PeekInventory.isFiller(slotIndex)) return;
        super.onSlotClick(slotIndex, button, actionType, player);
    }
}
