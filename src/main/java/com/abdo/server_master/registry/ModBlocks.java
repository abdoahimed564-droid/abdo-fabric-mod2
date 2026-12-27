package com.abdo.server_master.registry;

import com.abdo.server_master.ServermasterMod;
import com.abdo.server_master.block.DashPadBlockBlock;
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
    public static final Block STRONG_1 = registerBlock("strong_1", new Block(BlockBehaviour.Properties.of().strength(6f, 80f).sound(SoundType.METAL).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "strong_1")))));
    public static final Block DASH_PAD_BLOCK = registerBlock("dash_pad_block", new DashPadBlockBlock(BlockBehaviour.Properties.of().strength(2.5f, 6f).sound(SoundType.METAL).lightLevel(state -> 10).requiresCorrectToolForDrops().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "dash_pad_block")))));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, name);
        Item.Properties itemProps = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProps));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void register() {
        ServermasterMod.LOGGER.info("Registering blocks for " + ServermasterMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(STRONG_1);
            output.accept(DASH_PAD_BLOCK);
        });
    }
}
