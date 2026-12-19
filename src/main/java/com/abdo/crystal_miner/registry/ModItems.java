package com.abdo.crystal_miner.registry;

import com.abdo.crystal_miner.CrystalminerMod;
import com.abdo.crystal_miner.item.CrystalAppleItem;
import com.abdo.crystal_miner.item.CrystalAxeItem;
import com.abdo.crystal_miner.item.CrystalPickaxeItem;
import com.abdo.crystal_miner.item.CrystalShardItem;
import com.abdo.crystal_miner.item.MinerControlTabletItem;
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
    public static final Item CRYSTAL_SHARD = registerItem("crystal_shard", new CrystalShardItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "crystal_shard"))).stacksTo(64).rarity(Rarity.RARE)));
    public static final Item CRYSTAL_PICKAXE = registerItem("crystal_pickaxe", new CrystalPickaxeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "crystal_pickaxe"))).durability(2400).rarity(Rarity.EPIC)));
    public static final Item CRYSTAL_AXE = registerItem("crystal_axe", new CrystalAxeItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "crystal_axe"))).durability(2000).rarity(Rarity.RARE)));
    public static final Item MINER_CONTROL_TABLET = registerItem("miner_control_tablet", new MinerControlTabletItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "miner_control_tablet"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item CRYSTAL_APPLE = registerItem("crystal_apple", new CrystalAppleItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, "crystal_apple"))).stacksTo(16).rarity(Rarity.UNCOMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(CrystalminerMod.MOD_ID, name), item);
    }

    public static void register() {
        CrystalminerMod.LOGGER.info("Registering items for " + CrystalminerMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(CRYSTAL_SHARD);
            output.accept(CRYSTAL_PICKAXE);
            output.accept(CRYSTAL_AXE);
            output.accept(MINER_CONTROL_TABLET);
            output.accept(CRYSTAL_APPLE);
            output.accept(ModBlocks.GLOWING_CRYSTAL_ORE.asItem());
            output.accept(ModBlocks.CRYSTAL_CORE_BLOCK.asItem());
        });
    }
}
