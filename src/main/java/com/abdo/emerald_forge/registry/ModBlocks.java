package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.block.NeonCoreBlockBlock;
import com.abdo.emerald_forge.block.PortalAltarBlock;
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
    public static final Block NEON_CORE_BLOCK = registerBlock("neon_core_block", new NeonCoreBlockBlock(BlockBehaviour.Properties.of().strength(3.5f, 12f).sound(BlockSoundSets.METAL).lightLevel(state -> 12).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "neon_core_block")))));
    public static final Block PORTAL_ALTAR = registerBlock("portal_altar", new PortalAltarBlock(BlockBehaviour.Properties.of().strength(5f, 30f).sound(BlockSoundSets.AMETHYST).lightLevel(state -> 13).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "portal_altar")))));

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
            output.accept(NEON_CORE_BLOCK);
            output.accept(PORTAL_ALTAR);
        });
    }
}
