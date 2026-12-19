package com.abdo.crystal_miner.registry;

import com.abdo.crystal_miner.CrystalminerMod;
import com.abdo.crystal_miner.block.CrystalCoreBlockBlock;
import com.abdo.crystal_miner.block.GlowingCrystalOreBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block GLOWING_CRYSTAL_ORE = registerBlock(
            "glowing_crystal_ore",
            new GlowingCrystalOreBlock(
                    BlockBehaviour.Properties.of()
                            .strength(4.5f, 8f)
                            .sound(BlockSoundSets.AMETHYST)
                            .lightLevel(state -> 12)
                            .requiresCorrectToolForDrops()
                            .setId(ResourceKey.create(
                                    Registries.BLOCK,
                                    Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "glowing_crystal_ore")
                            ))
            )
    );
    public static final Block CRYSTAL_CORE_BLOCK = registerBlock(
            "crystal_core_block",
            new CrystalCoreBlockBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 12f)
                            .sound(BlockSoundSets.AMETHYST)
                            .lightLevel(state -> 15)
                            .requiresCorrectToolForDrops()
                            .setId(ResourceKey.create(
                                    Registries.BLOCK,
                                    Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "crystal_core_block")
                            ))
            )
    );

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, name);
        Item.Properties itemProps = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProps));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void register() {
        CrystalminerMod.LOGGER.info("Registering blocks for " + CrystalminerMod.MOD_ID);
    }
}
