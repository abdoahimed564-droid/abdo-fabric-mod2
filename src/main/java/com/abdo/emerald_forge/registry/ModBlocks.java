package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.block.NeonCoreBlockBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block NEON_CORE_BLOCK = registerBlock("neon_core_block", new NeonCoreBlockBlock(AbstractBlock.Settings.create().strength(3.5f, 12f).sounds(BlockSoundGroup.METAL).luminance(state -> 12).requiresTool().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(EmeraldforgeMod.MOD_ID, "neon_core_block")))));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.of(EmeraldforgeMod.MOD_ID, name);
        Item.Settings itemSettings = new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, id));
        Registry.register(Registries.ITEM, id, new BlockItem(block, itemSettings));
        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void register() {
        EmeraldforgeMod.LOGGER.info("Registering blocks for " + EmeraldforgeMod.MOD_ID);
    }
}
