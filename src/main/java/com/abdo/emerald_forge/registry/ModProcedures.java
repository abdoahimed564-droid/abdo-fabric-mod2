package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class ModProcedures {
    private record ScheduledTask(int ticksRemaining, Runnable task) {}
    private static final List<ScheduledTask> PENDING_TASKS = new ArrayList<>();

    public static void registerEvents() {
        // Procedure hooks registered cleanly
    }

    public static void scheduleTicks(World world, int ticks, Runnable task) {
        if (!world.isClient) {
            PENDING_TASKS.add(new ScheduledTask(Math.max(1, ticks), task));
        }
    }

    public static void executeById(String procedureId, World world, ServerPlayerEntity player) {
        switch (procedureId) {
            case "on_wand_use" -> executeOnWandUse(world, player);
            default -> {}
        }
    }

    /**
     * Procedure: Wand Pulse Procedure
     * Trigger: on_item_right_click
     * Sends a greeting, checks sneak state, plays a chime, and spawns emerald particles.
     */
    public static void executeOnWandUse(World world, ServerPlayerEntity player) {
        if (player.isSneaking()) {
            player.sendMessage(Text.literal("Sneak boost activated!"), false);
        } else {
            player.sendMessage(Text.literal("Hub pulse triggered!"), false);
        }
        world.playSound(null, player.getBlockPos(), SoundEvent.of(Identifier.of("minecraft:entity.experience_orb.pickup")), SoundCategory.PLAYERS, 1F, 1.2F);
        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 16, 0.5, 0.5, 0.5, 0.05);
        }
        {
            Item giveTarget = Registries.ITEM.get(Identifier.of("minecraft:emerald"));
            player.getInventory().offerOrDrop(new ItemStack(giveTarget, 1));
        }
    }
}
