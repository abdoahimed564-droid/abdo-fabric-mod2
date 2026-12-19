package com.abdo.crystal_miner.registry;

import com.abdo.crystal_miner.CrystalminerpackMod;
import com.abdo.crystal_miner.item.CrystalPickaxeItem;
import com.abdo.crystal_miner.item.CrystalAxeItem;
import com.abdo.crystal_miner.item.CrystalShardItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final Item CRYSTAL_PICKAXE = registerItem("crystal_pickaxe", new CrystalPickaxeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, "crystal_pickaxe"))).durability(2100).rarity(Rarity.RARE)));
    public static final Item CRYSTAL_AXE = registerItem("crystal_axe", new CrystalAxeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, "crystal_axe"))).durability(1900).rarity(Rarity.RARE)));
    public static final Item CRYSTAL_SHARD = registerItem("crystal_shard", new CrystalShardItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, "crystal_shard"))).stacksTo(64).rarity(Rarity.UNCOMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerpackMod.MOD_ID, name), item);
    }

    public static void register() {
        CrystalminerpackMod.LOGGER.info("Registering items for " + CrystalminerpackMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(CRYSTAL_PICKAXE);
            output.accept(CRYSTAL_AXE);
            output.accept(CRYSTAL_SHARD);
        });
    }
}
