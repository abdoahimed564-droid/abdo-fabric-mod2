package com.abdo.bot_commander.registry;

import com.abdo.bot_commander.BotcommanderMod;
import com.abdo.bot_commander.item.BotControllerItem;
import com.abdo.bot_commander.item.BuilderWandItem;
import com.abdo.bot_commander.item.BotCoreItem;
import com.abdo.bot_commander.item.EnergyCellItem;
import com.abdo.bot_commander.item.CommandBladeItem;
import com.abdo.bot_commander.item.SignalBeaconItem;
import com.abdo.bot_commander.item.ArabicControllerItem;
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
    public static final Item BOT_CONTROLLER = registerItem("bot_controller", new BotControllerItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "bot_controller"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item BUILDER_WAND = registerItem("builder_wand", new BuilderWandItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "builder_wand"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item BOT_CORE = registerItem("bot_core", new BotCoreItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "bot_core"))).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item ENERGY_CELL = registerItem("energy_cell", new EnergyCellItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "energy_cell"))).stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final Item COMMAND_BLADE = registerItem("command_blade", new CommandBladeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "command_blade"))).sword(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1850, 2.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 9.0F, -2.2F).rarity(Rarity.EPIC)));
    public static final Item SIGNAL_BEACON = registerItem("signal_beacon", new SignalBeaconItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "signal_beacon"))).stacksTo(8).rarity(Rarity.UNCOMMON)));
    public static final Item ARABIC_CONTROLLER = registerItem("arabic_controller", new ArabicControllerItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "arabic_controller"))).stacksTo(1).rarity(Rarity.RARE)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, name), item);
    }

    public static void register() {
        BotcommanderMod.LOGGER.info("Registering items for " + BotcommanderMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(BOT_CONTROLLER);
            output.accept(BUILDER_WAND);
            output.accept(BOT_CORE);
            output.accept(ENERGY_CELL);
            output.accept(COMMAND_BLADE);
            output.accept(SIGNAL_BEACON);
            output.accept(ARABIC_CONTROLLER);
        });
    }
}
