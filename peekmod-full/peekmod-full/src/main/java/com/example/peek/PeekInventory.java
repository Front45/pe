package com.example.peek;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

/**
 * Окно 9x6, которое напрямую проксирует инвентарь выбранного игрока.
 * Раскладка:
 *  ряд 0: шлем, нагрудник, поножи, ботинки, -, левая рука, -, -, -
 *  ряды 1-3: основной инвентарь (слоты 9-35)
 *  ряд 4: хотбар (слоты 0-8)
 *  ряд 5: заполнитель
 */
public class PeekInventory implements Inventory {
    private final PlayerInventory inv;

    public PeekInventory(ServerPlayerEntity target) {
        this.inv = target.getInventory();
    }

    /** Индекс слота в PlayerInventory или -1 для заполнителя. */
    public static int map(int slot) {
        if (slot >= 0 && slot <= 3) return 39 - slot;   // 39 шлем, 38 грудь, 37 поножи, 36 ботинки
        if (slot == 5) return 40;                        // левая рука
        if (slot >= 9 && slot <= 35) return slot;        // основной инвентарь
        if (slot >= 36 && slot <= 44) return slot - 36;  // хотбар
        return -1;
    }

    public static boolean isFiller(int slot) {
        return slot >= 0 && slot < 54 && map(slot) == -1;
    }

    @Override public int size() { return 54; }

    @Override public boolean isEmpty() { return false; }

    @Override
    public ItemStack getStack(int slot) {
        int m = map(slot);
        if (m == -1) {
            ItemStack pane = new ItemStack(Items.GRAY_STAINED_GLASS_PANE);
            pane.set(DataComponentTypes.CUSTOM_NAME, Text.literal(" "));
            return pane;
        }
        return inv.getStack(m);
    }

    @Override
    public ItemStack removeStack(int slot, int amount) {
        int m = map(slot);
        return m == -1 ? ItemStack.EMPTY : inv.removeStack(m, amount);
    }

    @Override
    public ItemStack removeStack(int slot) {
        int m = map(slot);
        return m == -1 ? ItemStack.EMPTY : inv.removeStack(m);
    }

    @Override
    public void setStack(int slot, ItemStack stack) {
        int m = map(slot);
        if (m != -1) inv.setStack(m, stack);
    }

    @Override
    public boolean isValid(int slot, ItemStack stack) {
        return map(slot) != -1;
    }

    @Override public void markDirty() { inv.markDirty(); }

    @Override public boolean canPlayerUse(PlayerEntity player) { return true; }

    @Override public void clear() { /* намеренно ничего не делаем */ }
}
