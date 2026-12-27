package com.abdo.server_master.registry;

import com.abdo.server_master.ServermasterMod;
import com.abdo.server_master.item.WeatherWandItem;
import com.abdo.server_master.item.BuildToolItem;
import com.abdo.server_master.item.ModSwordItem;
import com.abdo.server_master.item.Food4Item;
import com.abdo.server_master.item.DashWandProItem;
import com.abdo.server_master.item.DashBeaconKeyItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final Item WEATHER_WAND = registerItem("weather_wand", new WeatherWandItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "weather_wand"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item BUILD_TOOL = registerItem("build_tool", new BuildToolItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "build_tool"))).pickaxe(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 10000, 5.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 49.0F, 0.0F).rarity(Rarity.RARE)));
    public static final Item MOD_SWORD = registerItem("mod_sword", new ModSwordItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "mod_sword"))).sword(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2500, 2.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 49.0F, 0.0F).rarity(Rarity.EPIC)));
    public static final Item FOOD_4 = registerItem("food_4", new Food4Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "food_4"))).stacksTo(64).rarity(Rarity.EPIC)));
    public static final Item DASH_WAND_PRO = registerItem("dash_wand_pro", new DashWandProItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "dash_wand_pro"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item DASH_BEACON_KEY = registerItem("dash_beacon_key", new DashBeaconKeyItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, "dash_beacon_key"))).stacksTo(1).rarity(Rarity.UNCOMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ServermasterMod.MOD_ID, name), item);
    }

    private static final ThreadLocal<Boolean> IS_AREA_MINING = ThreadLocal.withInitial(() -> false);
    private static final int MAX_AREA_BREAKS = 512;

    private static int getAreaRadius(ItemStack tool) {
        if (tool.is(BUILD_TOOL)) return 5;
        return 0;
    }

    private static int getAreaDepth(ItemStack tool) {
        if (tool.is(BUILD_TOOL)) return 11;
        return 1;
    }

    private static void registerAreaMining() {
        PlayerBlockBreakEvents.AFTER.register((level, player, originPos, state, blockEntity) -> {
            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || IS_AREA_MINING.get()) {
                return;
            }
            ItemStack mainHand = serverPlayer.getMainHandItem();
            int radius = getAreaRadius(mainHand);
            int depth = getAreaDepth(mainHand);
            if (radius <= 0 && depth <= 1) {
                return;
            }
            Direction lookDir = serverPlayer.getXRot() > 45.0F
                    ? Direction.DOWN
                    : (serverPlayer.getXRot() < -45.0F ? Direction.UP : serverPlayer.getDirection());
            boolean verticalPlane = lookDir.getAxis() != Direction.Axis.Y;
            boolean alongZ = lookDir.getAxis() == Direction.Axis.Z;
            int stepX = lookDir.getStepX();
            int stepY = lookDir.getStepY();
            int stepZ = lookDir.getStepZ();

            IS_AREA_MINING.set(true);
            try {
                int broken = 0;
                for (int d = 0; d < depth; d++) {
                    for (int a = -radius; a <= radius; a++) {
                        for (int b = -radius; b <= radius; b++) {
                            if (a == 0 && b == 0 && d == 0) continue;
                            if (broken >= MAX_AREA_BREAKS || serverPlayer.getMainHandItem().isEmpty()) {
                                return;
                            }
                            int dx = !verticalPlane ? a : (alongZ ? a : d * stepX);
                            int dy = !verticalPlane ? d * stepY : b;
                            int dz = !verticalPlane ? b : (alongZ ? d * stepZ : a);
                            BlockPos target = originPos.offset(dx, dy, dz);
                            BlockState targetState = level.getBlockState(target);
                            if (!targetState.isAir() && targetState.getDestroySpeed(level, target) >= 0.0F) {
                                serverPlayer.gameMode.destroyBlock(target);
                                broken++;
                            }
                        }
                    }
                }
            } finally {
                IS_AREA_MINING.set(false);
            }
        });
    }

    public static void register() {
        ServermasterMod.LOGGER.info("Registering items for " + ServermasterMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(WEATHER_WAND);
            output.accept(BUILD_TOOL);
            output.accept(MOD_SWORD);
            output.accept(FOOD_4);
            output.accept(DASH_WAND_PRO);
            output.accept(DASH_BEACON_KEY);
        });
        registerAreaMining();
    }
}
