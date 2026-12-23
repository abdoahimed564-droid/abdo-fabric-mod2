package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class ModProcedures {
    private record ScheduledTask(int ticksRemaining, Runnable task) {}
    private static final List<ScheduledTask> PENDING_TASKS = new ArrayList<>();

    public static void registerEvents() {
        // Procedure hooks registered cleanly
    }

    public static void scheduleTicks(Level level, int ticks, Runnable task) {
        if (!level.isClientSide()) {
            PENDING_TASKS.add(new ScheduledTask(Math.max(1, ticks), task));
        }
    }

    public static void executeById(String procedureId, Level level, ServerPlayer player) {
        switch (procedureId) {
            case "on_wand_use" -> executeOnWandUse(level, player);
            case "warp_pulse" -> executeWarpPulse(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Wand Pulse Procedure
     * Trigger: on_item_right_click
     * Sends a greeting, checks sneak state, plays a chime, and spawns emerald particles.
     */
    public static void executeOnWandUse(Level level, ServerPlayer player) {
        if (player.isShiftKeyDown()) {
            player.sendSystemMessage(Component.literal("Sneak boost activated!"));
        } else {
            player.sendSystemMessage(Component.literal("Hub pulse triggered!"));
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1.2F);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 16, 0.5, 0.5, 0.5, 0.05);
        }
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
    }

    /**
     * Procedure: Warp Portal Pulse
     * Trigger: on_item_right_click
     * صوت بورتال وجزيئات إندر أرجوانية.
     */
    public static void executeWarpPulse(Level level, ServerPlayer player) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0, player.getZ(), 24, 0.5, 0.5, 0.5, 0.05);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.enderman.teleport")), SoundSource.PLAYERS, 0.9F, 1.1F);
        player.sendSystemMessage(Component.literal("طاقة البوابة جاهزة!"));
    }
}
