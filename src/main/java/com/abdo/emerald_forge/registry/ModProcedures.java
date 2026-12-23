package com.abdo.emerald_forge.registry;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ModProcedures {
    private static class ScheduledTask {
        int ticksRemaining;
        final Runnable task;

        ScheduledTask(int ticksRemaining, Runnable task) {
            this.ticksRemaining = ticksRemaining;
            this.task = task;
        }
    }

    private static final List<ScheduledTask> PENDING_TASKS = new ArrayList<>();

    public static void registerEvents() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Iterator<ScheduledTask> it = PENDING_TASKS.iterator();
            while (it.hasNext()) {
                ScheduledTask entry = it.next();
                entry.ticksRemaining--;
                if (entry.ticksRemaining <= 0) {
                    entry.task.run();
                    it.remove();
                }
            }
        });
    }

    public static void scheduleTicks(Level level, int ticks, Runnable task) {
        if (!level.isClientSide()) {
            PENDING_TASKS.add(new ScheduledTask(Math.max(1, ticks), task));
        }
    }

    public static void executeById(String procedureId, Level level, ServerPlayer player) {
        switch (procedureId) {
            case "on_wand_use" -> executeOnWandUse(level, player);
            case "on_warp_scroll_use" -> executeOnWarpScrollUse(level, player);
            case "on_admin_heal" -> executeOnAdminHeal(level, player);
            case "on_give_starter_kit" -> executeOnGiveStarterKit(level, player);
            default -> {}
        }
    }

    public static void executeOnWandUse(Level level, ServerPlayer player) {
        if (player.isShiftKeyDown()) {
            player.sendSystemMessage(Component.literal("Sneak boost activated!"));
        } else {
            player.sendSystemMessage(Component.literal("Hub pulse triggered!"));
        }
        level.playSound(
                null,
                player.blockPosition(),
                SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")),
                SoundSource.PLAYERS,
                1F,
                1.2F
        );
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ParticleTypes.HAPPY_VILLAGER,
                    player.getX(),
                    player.getY() + 1.0,
                    player.getZ(),
                    16,
                    0.5,
                    0.5,
                    0.5,
                    0.05
            );
        }
        Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
        ItemStack giveStack = new ItemStack(giveTarget, 1);
        if (!player.getInventory().add(giveStack)) {
            Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
        }
    }

    public static void executeOnWarpScrollUse(Level level, ServerPlayer player) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        BlockPos spawnPos = serverLevel.getSharedSpawnPos();
        player.sendSystemMessage(Component.literal("Warping to spawn in 1 second..."));
        scheduleTicks(level, 20, () -> {
            player.teleportTo(serverLevel, spawnPos.getX() + 0.5, spawnPos.getY() + 1.0, spawnPos.getZ() + 0.5, player.getYRot(), player.getXRot());
            serverLevel.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0, player.getZ(), 32, 0.4, 0.8, 0.4, 0.1);
            level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.enderman.teleport")), SoundSource.PLAYERS, 1F, 1F);
        });
    }

    public static void executeOnAdminHeal(Level level, ServerPlayer player) {
        player.setHealth(player.getMaxHealth());
        player.getFoodData().setFoodLevel(20);
        player.getFoodData().setSaturation(5.0f);
        player.sendSystemMessage(Component.literal("Health and hunger restored!"));
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.HEART, player.getX(), player.getY() + 1.5, player.getZ(), 12, 0.4, 0.4, 0.4, 0.05);
        }
    }

    public static void executeOnGiveStarterKit(Level level, ServerPlayer player) {
        giveOrDrop(level, player, new ItemStack(ModItems.WAND_4, 1));
        giveOrDrop(level, player, new ItemStack(ModItems.WARP_SCROLL, 3));
        giveOrDrop(level, player, new ItemStack(ModItems.EMERALD_SHARD, 16));
        player.sendSystemMessage(Component.literal("Emerald Forge starter kit delivered!"));
    }

    private static void giveOrDrop(Level level, ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), stack);
        }
    }
}
