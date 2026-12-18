package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminWandItem;
import com.abdo.emerald_forge.item.WarpScrollItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final Item ADMIN_WAND = registerItem("admin_wand", new AdminWandItem(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(EmeraldforgeMod.MOD_ID, "admin_wand"))).maxDamage(256).rarity(Rarity.EPIC)));
    public static final Item WARP_SCROLL = registerItem("warp_scroll", new WarpScrollItem(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(EmeraldforgeMod.MOD_ID, "warp_scroll"))).maxCount(16).rarity(Rarity.RARE)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(EmeraldforgeMod.MOD_ID, name), item);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(ADMIN_WAND);
            entries.add(WARP_SCROLL);
        });
    }
}
