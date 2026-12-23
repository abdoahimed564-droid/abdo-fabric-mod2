package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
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
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static Block NEON_CORE_BLOCK;
    public static Block STRONG_2;
    public static Block EMERALD_BEACON_BLOCK;
    public static Block PORTAL_ANCHOR_BLOCK;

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

        NEON_CORE_BLOCK = registerBlock(
                "neon_core_block",
                new Block(BlockBehaviour.Properties.of()
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "neon_core_block")))
                        .strength(3.0f, 6.0f)
                        .lightLevel(state -> 12))
        );

        STRONG_2 = registerBlock(
                "strong_2",
                new Block(BlockBehaviour.Properties.of()
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "strong_2")))
                        .strength(5.0f, 12.0f))
        );

        EMERALD_BEACON_BLOCK = registerBlock(
                "emerald_beacon_block",
                new Block(BlockBehaviour.Properties.of()
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "emerald_beacon_block")))
                        .strength(4.0f, 10.0f)
                        .lightLevel(state -> 15))
        );

        PORTAL_ANCHOR_BLOCK = registerBlock(
                "portal_anchor_block",
                new Block(BlockBehaviour.Properties.of()
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "portal_anchor_block")))
                        .strength(6.0f, 18.0f)
                        .lightLevel(state -> 8))
        );

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(NEON_CORE_BLOCK);
            output.accept(STRONG_2);
            output.accept(EMERALD_BEACON_BLOCK);
            output.accept(PORTAL_ANCHOR_BLOCK);
        });
    }
}
