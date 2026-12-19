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
            case "crystal_miner_pulse" -> executeCrystalMinerPulse(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Miner Spark
     * Trigger: on_item_right_click
     * يعطي سرعة تعدين ومؤثر توهج كريستالي.
     */
    public static void executeCrystalMinerPulse(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @p minecraft:haste 45 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.GLOW, player.getX(), player.getY() + 1.0, player.getZ(), 18, 0.5, 0.5, 0.5, 0.05);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:block.amethyst_block.chime")), SoundSource.PLAYERS, 1F, 1.1F);
        player.sendOverlayMessage(Component.literal("Crystal Haste ready!"));
    }
}
