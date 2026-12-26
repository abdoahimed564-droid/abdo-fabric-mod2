package com.abdo.bot_commander.registry;

import com.abdo.bot_commander.BotcommanderMod;
import com.abdo.bot_commander.block.DefenseTurretBlockBlock;
import com.abdo.bot_commander.block.TowerAnchorBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block BOT_STATION = registerBlock("bot_station", new Block(BlockBehaviour.Properties.of().strength(4f, 12f).sound(BlockSoundSets.METAL).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "bot_station")))));
    public static final Block DEFENSE_TURRET_BLOCK = registerBlock("defense_turret_block", new DefenseTurretBlockBlock(BlockBehaviour.Properties.of().strength(5f, 20f).sound(BlockSoundSets.METAL).lightLevel(state -> 12).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "defense_turret_block")))));
    public static final Block TOWER_ANCHOR = registerBlock("tower_anchor", new TowerAnchorBlock(BlockBehaviour.Properties.of().strength(3.5f, 10f).sound(BlockSoundSets.STONE).lightLevel(state -> 8).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "tower_anchor")))));
    public static final Block QUANTUM_ORE = registerBlock("quantum_ore", new Block(BlockBehaviour.Properties.of().strength(3f, 6f).sound(BlockSoundSets.DEEPSLATE).lightLevel(state -> 4).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "quantum_ore")))));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, name);
        Item.Properties itemProps = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProps));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void register() {
        BotcommanderMod.LOGGER.info("Registering blocks for " + BotcommanderMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(BOT_STATION);
            output.accept(DEFENSE_TURRET_BLOCK);
            output.accept(TOWER_ANCHOR);
            output.accept(QUANTUM_ORE);
        });
    }
}
