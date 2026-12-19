package com.abdo.crystal_miner.registry;

import com.abdo.crystal_miner.network.ModPayloads;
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
            case "crystal_quarry_break" -> executeCrystalQuarryBreak(level, player);
            case "mining_haste_boost" -> executeMiningHasteBoost(level, player);
            case "distribute_crystal_gift" -> executeDistributeCrystalGift(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Crystal Quarry 10x10 Break
     * Trigger: on_block_break
     * Excavates a 10x10 area of blocks when mining with crystal power.
     */
    public static void executeCrystalQuarryBreak(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        if (player.level().getServer() != null) {
            String cmd0 = "execute at @p run fill ~-5 ~0 ~-5 ~4 ~0 ~4 minecraft:air destroy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd0);
        }
        player.sendSystemMessage(Component.literal("Crystal Quarry cleared a 10x10 mining area!"));
    }

    /**
     * Procedure: Crystal Haste Surge
     * Trigger: on_item_right_click
     * Grants Haste III and Night Vision for rapid underground mining.
     */
    public static void executeMiningHasteBoost(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            String cmd1 = "effect give @p minecraft:haste 120 2 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd1);
        }
        if (player.level().getServer() != null) {
            String cmd2 = "effect give @p minecraft:night_vision 120 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd2);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Crystal Haste III and Night Vision activated!"));
    }

    /**
     * Procedure: Distribute Crystal Gift
     * Trigger: on_gui_button_click
     * Announces and distributes crystal shards and haste to all players.
     */
    public static void executeDistributeCrystalGift(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            String cmd3 = "give @a crystal_miner:crystal_shard 12".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd3);
        }
        if (player.level().getServer() != null) {
            String cmd4 = "effect give @a minecraft:haste 180 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd4);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        if (player.level().getServer() != null) {
            String cmd5 = "say A Crystal Miner gift bundle has been delivered to all players!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            var srv = player.level().getServer();
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd5);
        }
    }
}
