package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminToolItem;
import com.abdo.emerald_forge.item.WandItem;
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
    public static Item WARP_SCROLL;
    public static Item PICKAXE_3;
    public static Item WAND_4;
    public static Item AXE_5;
    public static Item ADMIN_TOOL;
    public static Item EMERALD_SHARD;

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    private static Item.Properties props(String name, Rarity rarity) {
        Identifier id = Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name);
        return new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .rarity(rarity);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);

        WARP_SCROLL = registerItem("warp_scroll", new WarpScrollItem(props("warp_scroll", Rarity.UNCOMMON).stacksTo(16)));
        PICKAXE_3 = registerItem("pickaxe_3", new Item(props("pickaxe_3", Rarity.RARE).durability(1800)));
        WAND_4 = registerItem("wand_4", new WandItem(props("wand_4", Rarity.EPIC).durability(512)));
        AXE_5 = registerItem("axe_5", new Item(props("axe_5", Rarity.RARE).durability(1600)));
        ADMIN_TOOL = registerItem("admin_tool", new AdminToolItem(props("admin_tool", Rarity.EPIC).stacksTo(1)));
        EMERALD_SHARD = registerItem("emerald_shard", new Item(props("emerald_shard", Rarity.COMMON).stacksTo(64)));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(WARP_SCROLL);
            output.accept(PICKAXE_3);
            output.accept(WAND_4);
            output.accept(AXE_5);
            output.accept(ADMIN_TOOL);
            output.accept(EMERALD_SHARD);
        });
    }
}
