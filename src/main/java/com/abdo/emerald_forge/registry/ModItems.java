package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.WorldControllerItem;
import com.abdo.emerald_forge.item.ArAdminBookItem;
import com.abdo.emerald_forge.item.BroadcastHornItem;
import com.abdo.emerald_forge.item.PlayerMenuGemItem;
import com.abdo.emerald_forge.item.WarpCompassItem;
import com.abdo.emerald_forge.item.PeaceFruitItem;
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
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final Item WORLD_CONTROLLER = registerItem("world_controller", new WorldControllerItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "world_controller"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item AR_ADMIN_BOOK = registerItem("ar_admin_book", new ArAdminBookItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "ar_admin_book"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item BROADCAST_HORN = registerItem("broadcast_horn", new BroadcastHornItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "broadcast_horn"))).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item PLAYER_MENU_GEM = registerItem("player_menu_gem", new PlayerMenuGemItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "player_menu_gem"))).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item WARP_COMPASS = registerItem("warp_compass", new WarpCompassItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_compass"))).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item PEACE_FRUIT = registerItem("peace_fruit", new PeaceFruitItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "peace_fruit"))).stacksTo(16).rarity(Rarity.UNCOMMON)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    private static final ThreadLocal<Boolean> IS_AREA_MINING = ThreadLocal.withInitial(() -> false);
    private static final int MAX_AREA_BREAKS = 512;

    private static int getAreaRadius(ItemStack tool) {
        if (tool.is(BROADCAST_HORN)) return 1;
        return 0;
    }

    private static int getAreaDepth(ItemStack tool) {
        if (tool.is(BROADCAST_HORN)) return 3;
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
        EmeraldforgeMod.LOGGER.info("Registering items for " + EmeraldforgeMod.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(WORLD_CONTROLLER);
            output.accept(AR_ADMIN_BOOK);
            output.accept(BROADCAST_HORN);
            output.accept(PLAYER_MENU_GEM);
            output.accept(WARP_COMPASS);
            output.accept(PEACE_FRUIT);
        });
        registerAreaMining();
    }
}
