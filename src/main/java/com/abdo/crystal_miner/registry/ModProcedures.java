package com.abdo.crystal_miner.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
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
            case "crystal_quarry_break" -> executeCrystalQuarryBreak(level, player);
            case "mining_haste_boost" -> executeMiningHasteBoost(level, player);
            case "distribute_crystal_gift" -> executeDistributeCrystalGift(level, player);
            default -> {}
        }
    }

    public static void executeCrystalQuarryBreak(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        if (player.level().getServer() != null) {
            String cmd = "execute at " + player.getName().getString() + " run fill ~-5 ~0 ~-5 ~4 ~0 ~4 minecraft:air destroy";
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        player.sendSystemMessage(Component.literal("Crystal Quarry cleared a 10x10 mining area!"));
    }

    public static void executeMiningHasteBoost(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            String name = player.getName().getString();
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "effect give " + name + " minecraft:haste 120 2 true");
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "effect give " + name + " minecraft:night_vision 120 0 true");
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Crystal Haste III and Night Vision activated!"));
    }

    public static void executeDistributeCrystalGift(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "give @a crystal_miner:crystal_shard 12");
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "effect give @a minecraft:haste 180 1 true");
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "say A Crystal Miner gift bundle has been delivered to all players!");
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
    }
}
