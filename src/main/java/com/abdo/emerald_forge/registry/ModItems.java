package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminWandItem;
import com.abdo.emerald_forge.item.WarpScrollItem;
import com.abdo.emerald_forge.item.MagicItem3Item;
import com.abdo.emerald_forge.item.WarpWandItem;
import com.abdo.emerald_forge.item.BlinkScrollItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final Item ADMIN_WAND = registerItem("admin_wand", new AdminWandItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "admin_wand"))).durability(256).rarity(Rarity.EPIC)));
    public static final Item WARP_SCROLL = registerItem("warp_scroll", new WarpScrollItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_scroll"))).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item MAGIC_ITEM_3 = registerItem("magic_item_3", new MagicItem3Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "magic_item_3"))).sword(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 128, 2.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 4.0F, -2.4F).rarity(Rarity.RARE)));
    public static final Item WARP_WAND = registerItem("warp_wand", new WarpWandItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_wand"))).durability(350).rarity(Rarity.EPIC)));
    public static final Item BLINK_SCROLL = registerItem("blink_scroll", new BlinkScrollItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "blink_scroll"))).stacksTo(16).rarity(Rarity.RARE)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(ADMIN_WAND);
            output.accept(WARP_SCROLL);
            output.accept(MAGIC_ITEM_3);
            output.accept(WARP_WAND);
            output.accept(BLINK_SCROLL);
        });
    }
}
