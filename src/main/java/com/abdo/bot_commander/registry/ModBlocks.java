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
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block BOT_STATION = registerBlock("bot_station", new Block(BlockBehaviour.Properties.of().strength(4f, 12f).sound(SoundType.METAL).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "bot_station")))));
    public static final Block DEFENSE_TURRET_BLOCK = registerBlock("defense_turret_block", new DefenseTurretBlockBlock(BlockBehaviour.Properties.of().strength(5f, 20f).sound(SoundType.METAL).lightLevel(state -> 12).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "defense_turret_block")))));
    public static final Block TOWER_ANCHOR = registerBlock("tower_anchor", new TowerAnchorBlock(BlockBehaviour.Properties.of().strength(3.5f, 10f).sound(SoundType.STONE).lightLevel(state -> 8).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "tower_anchor")))));
    public static final Block QUANTUM_ORE = registerBlock("quantum_ore", new Block(BlockBehaviour.Properties.of().strength(3f, 6f).sound(SoundType.DEEPSLATE).lightLevel(state -> 4).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "quantum_ore")))));
    public static final Block BOT_FACTORY_BLOCK = registerBlock("bot_factory_block", new Block(BlockBehaviour.Properties.of().strength(4.5f, 10f).sound(SoundType.METAL).lightLevel(state -> 8).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "bot_factory_block")))));
    public static final Block NEON_BARRIER_BLOCK = registerBlock("neon_barrier_block", new Block(BlockBehaviour.Properties.of().strength(3f, 12f).sound(SoundType.GLASS).lightLevel(state -> 12).requiresCorrectToolForDrops().noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "neon_barrier_block")))));
    public static final Block RADAR_CORE_BLOCK = registerBlock("radar_core_block", new Block(BlockBehaviour.Properties.of().strength(5f, 12f).sound(SoundType.METAL).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "radar_core_block")))));
    public static final Block REINFORCED_BOT_BRICK = registerBlock("reinforced_bot_brick", new Block(BlockBehaviour.Properties.of().strength(6f, 30f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "reinforced_bot_brick")))));
    public static final Block PLASMA_LAMP_BLOCK = registerBlock("plasma_lamp_block", new Block(BlockBehaviour.Properties.of().strength(1.5f, 4f).sound(SoundType.GLASS).lightLevel(state -> 15).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "plasma_lamp_block")))));
    public static final Block SUPPLY_CRATE_BLOCK = registerBlock("supply_crate_block", new Block(BlockBehaviour.Properties.of().strength(2.5f, 5f).sound(SoundType.WOOD).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BotcommanderMod.MOD_ID, "supply_crate_block")))));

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
            output.accept(BOT_FACTORY_BLOCK);
            output.accept(NEON_BARRIER_BLOCK);
            output.accept(RADAR_CORE_BLOCK);
            output.accept(REINFORCED_BOT_BRICK);
            output.accept(PLASMA_LAMP_BLOCK);
            output.accept(SUPPLY_CRATE_BLOCK);
        });
    }
}
