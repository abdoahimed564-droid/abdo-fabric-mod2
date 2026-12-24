package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.block.AdminConsoleBlock;
import com.abdo.emerald_forge.block.CoreBeaconBlock;
import com.abdo.emerald_forge.block.BroadcastPillarBlock;
import com.abdo.emerald_forge.block.PlayerKioskBlock;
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
    public static final Block ADMIN_CONSOLE = registerBlock("admin_console", new AdminConsoleBlock(BlockBehaviour.Properties.of().strength(4f, 12f).sound(BlockSoundSets.METAL).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "admin_console")))));
    public static final Block CORE_BEACON = registerBlock("core_beacon", new CoreBeaconBlock(BlockBehaviour.Properties.of().strength(3.5f, 10f).sound(BlockSoundSets.AMETHYST).lightLevel(state -> 15).requiresCorrectToolForDrops().noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "core_beacon")))));
    public static final Block BROADCAST_PILLAR = registerBlock("broadcast_pillar", new BroadcastPillarBlock(BlockBehaviour.Properties.of().strength(4f, 1200f).sound(BlockSoundSets.METAL).lightLevel(state -> 14).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "broadcast_pillar")))));
    public static final Block PLAYER_KIOSK = registerBlock("player_kiosk", new PlayerKioskBlock(BlockBehaviour.Properties.of().strength(3f, 20f).sound(BlockSoundSets.AMETHYST).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "player_kiosk")))));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name);
        Item.Properties itemProps = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProps));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering blocks for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(ADMIN_CONSOLE);
            output.accept(CORE_BEACON);
            output.accept(BROADCAST_PILLAR);
            output.accept(PLAYER_KIOSK);
        });
    }
}
