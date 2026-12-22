package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.WarpScrollItem;
import com.abdo.emerald_forge.item.Pickaxe3Item;
import com.abdo.emerald_forge.item.Wand4Item;
import com.abdo.emerald_forge.item.Axe5Item;
import com.abdo.emerald_forge.item.AdminToolItem;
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
    public static final Item WARP_SCROLL = registerItem("warp_scroll", new WarpScrollItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "warp_scroll"))).stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final Item PICKAXE_3 = registerItem("pickaxe_3", new Pickaxe3Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "pickaxe_3"))).pickaxe(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 10000, 50.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 49.0F, 0.0F).rarity(Rarity.RARE)));
    public static final Item WAND_4 = registerItem("wand_4", new Wand4Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "wand_4"))).durability(256).rarity(Rarity.EPIC)));
    public static final Item AXE_5 = registerItem("axe_5", new Axe5Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "axe_5"))).axe(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 10000, 50.0F, 0.0F, 15, ItemTags.DIAMOND_TOOL_MATERIALS), 24.0F, 0.0F).rarity(Rarity.RARE)));
    public static final Item ADMIN_TOOL = registerItem("admin_tool", new AdminToolItem());

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, name), item);
    }

    private static final ThreadLocal<Boolean> IS_AREA_MINING = ThreadLocal.withInitial(() -> false);

    private static int getAreaRadius(ItemStack tool) {
        if (tool.is(PICKAXE_3)) return 2;
        if (tool.is(AXE_5)) return 1;
        return 0;
    }

    private static void registerAreaMining() {
        PlayerBlockBreakEvents.AFTER.register((level, player, originPos, state, blockEntity) -> {
            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || IS_AREA_MINING.get()) {
                return;
            }
            ItemStack mainHand = serverPlayer.getMainHandItem();
            int radius = getAreaRadius(mainHand);
            if (radius <= 0) {
                return;
            }
            boolean verticalPlane = Math.abs(serverPlayer.getXRot()) <= 45.0F;
            Direction facing = serverPlayer.getDirection();
            boolean alongZ = facing.getAxis() == Direction.Axis.Z;

            IS_AREA_MINING.set(true);
            try {
                for (int a = -radius; a <= radius; a++) {
                    for (int b = -radius; b <= radius; b++) {
                        if (a == 0 && b == 0) continue;
                        if (serverPlayer.getMainHandItem().isEmpty()) break;
                        BlockPos target = !verticalPlane
                                ? originPos.offset(a, 0, b)
                                : (alongZ ? originPos.offset(a, b, 0) : originPos.offset(0, b, a));
                        BlockState targetState = level.getBlockState(target);
                        if (!targetState.isAir() && targetState.getDestroySpeed(level, target) >= 0.0F) {
                            serverPlayer.gameMode.destroyBlock(target);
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
            output.accept(WARP_SCROLL);
            output.accept(PICKAXE_3);
            output.accept(WAND_4);
            output.accept(AXE_5);
            // ADMIN_TOOL لا تضاف للوحة الإبداعية - أوامر فقط
        });
        registerAreaMining();
    }
}
