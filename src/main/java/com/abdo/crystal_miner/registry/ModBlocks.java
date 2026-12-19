package com.abdo.crystal_miner.registry;

import com.abdo.crystal_miner.CrystalminerpackMod;
import com.abdo.crystal_miner.block.CrystalOreBlock;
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
    public static final Block CRYSTAL_ORE = registerBlock("crystal_ore", new CrystalOreBlock(BlockBehaviour.Properties.of().strength(3f, 10f).sound(BlockSoundSets.AMETHYST).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, "crystal_ore")))));
    public static final Block CRYSTAL_GLASS = registerBlock("crystal_glass", new Block(BlockBehaviour.Properties.of().strength(3f, 10f).sound(BlockSoundSets.GLASS).lightLevel(state -> 6).requiresCorrectToolForDrops().noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, "crystal_glass")))));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, name);
        Item.Properties itemProps = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProps));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void register() {
        CrystalminerpackMod.LOGGER.info("Registering blocks for " + CrystalminerpackMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(CRYSTAL_ORE);
            output.accept(CRYSTAL_GLASS);
        });
    }
}
