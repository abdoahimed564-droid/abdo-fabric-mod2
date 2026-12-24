package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminTabletItem;
import com.abdo.emerald_forge.item.WorldControllerItem;
import com.abdo.emerald_forge.item.ForgeCoreItem;
import com.abdo.emerald_forge.item.AdminBladeItem;
import com.abdo.emerald_forge.item.VitalityElixirItem;
import com.abdo.emerald_forge.item.ArAdminBookItem;
import com.abdo.emerald_forge.item.BroadcastHornItem;
import com.abdo.emerald_forge.item.PlayerMenuGemItem;
import com.abdo.emerald_forge.item.WarpCompassItem;
import com.abdo.emerald_forge.item.PeaceFruitItem;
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
    public static final Item ADMIN_TABLET = registerItem("admin_tablet", new AdminTabletItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "admin_tablet"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item WORLD_CONTROLLER = registerItem("world_controller", new WorldControllerItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "world_controller"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item FORGE_CORE = registerItem("forge_core", new ForgeCoreItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "forge_core"))).stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final Item ADMIN_BLADE = registerItem("admin_blade", new AdminBladeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "admin_blade"))).sword(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2048, 2.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 9.0F, -2.2F).rarity(Rarity.EPIC)));
    public static final Item VITALITY_ELIXIR = registerItem("vitality_elixir", new VitalityElixirItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "vitality_elixir"))).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item AR_ADMIN_BOOK = registerItem("ar_admin_book", new ArAdminBookItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "ar_admin_book"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item BROADCAST_HORN = registerItem("broadcast_horn", new BroadcastHornItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "broadcast_horn"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item PLAYER_MENU_GEM = registerItem("player_menu_gem", new PlayerMenuGemItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "player_menu_gem"))).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item WARP_COMPASS = registerItem("warp_compass", new WarpCompassItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_compass"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item PEACE_FRUIT = registerItem("peace_fruit", new PeaceFruitItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "peace_fruit"))).stacksTo(16).rarity(Rarity.UNCOMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(ADMIN_TABLET);
            output.accept(WORLD_CONTROLLER);
            output.accept(FORGE_CORE);
            output.accept(ADMIN_BLADE);
            output.accept(VITALITY_ELIXIR);
            output.accept(AR_ADMIN_BOOK);
            output.accept(BROADCAST_HORN);
            output.accept(PLAYER_MENU_GEM);
            output.accept(WARP_COMPASS);
            output.accept(PEACE_FRUIT);
        });
    }
}
