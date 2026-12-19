package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminWandItem;
import com.abdo.emerald_forge.item.EmeraldTotemItem;
import com.abdo.emerald_forge.item.SuperPickaxeItem;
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
    public static final Item ADMIN_WAND = registerItem(
            "admin_wand",
            new AdminWandItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "admin_wand")))
                    .durability(512)
                    .rarity(Rarity.EPIC))
    );
    public static final Item WARP_SCROLL = registerItem(
            "warp_scroll",
            new WarpScrollItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_scroll")))
                    .stacksTo(32)
                    .rarity(Rarity.RARE))
    );
    public static final Item EMERALD_FORGE_TOTEM = registerItem(
            "emerald_forge_totem",
            new EmeraldTotemItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "emerald_forge_totem")))
                    .stacksTo(1)
                    .rarity(Rarity.EPIC))
    );
    public static final Item SUPER_PICKAXE_5X5 = registerItem(
            "super_pickaxe_5x5",
            new SuperPickaxeItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "super_pickaxe_5x5")))
                    .durability(5000)
                    .rarity(Rarity.EPIC))
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(ADMIN_WAND);
            output.accept(WARP_SCROLL);
            output.accept(EMERALD_FORGE_TOTEM);
            output.accept(SUPER_PICKAXE_5X5);
            output.accept(ModBlocks.NEON_CORE_BLOCK.asItem());
        });
    }
}
