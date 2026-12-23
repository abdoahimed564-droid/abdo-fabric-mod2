package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.Axe5Item;
import com.abdo.emerald_forge.item.Pickaxe3Item;
import com.abdo.emerald_forge.item.Wand4Item;
import com.abdo.emerald_forge.item.Wand5Item;
import com.abdo.emerald_forge.item.WarpScrollItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final Item AXE_5 = registerItem("axe_5", new Axe5Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "axe_5"))).stacksTo(64).rarity(Rarity.COMMON)));
    public static final Item PICKAXE_3 = registerItem("pickaxe_3", new Pickaxe3Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "pickaxe_3"))).stacksTo(64).rarity(Rarity.COMMON)));
    public static final Item WAND_4 = registerItem("wand_4", new Wand4Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "wand_4"))).stacksTo(64).rarity(Rarity.COMMON)));
    public static final Item WAND_5 = registerItem("wand_5", new Wand5Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "wand_5"))).stacksTo(64).rarity(Rarity.COMMON)));
    public static final Item WARP_SCROLL = registerItem("warp_scroll", new WarpScrollItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_scroll"))).stacksTo(64).rarity(Rarity.COMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(AXE_5);
            output.accept(PICKAXE_3);
            output.accept(WAND_4);
            output.accept(WAND_5);
            output.accept(WARP_SCROLL);
        });
    }
}
