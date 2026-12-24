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
            case "guardian_boost" -> executeGuardianBoost(level, player);
            case "save_world_alert" -> executeSaveWorldAlert(level, player);
            case "clear_day_preset" -> executeClearDayPreset(level, player);
            case "welcome_all_proc" -> executeWelcomeAllProc(level, player);
            case "server_alert_proc" -> executeServerAlertProc(level, player);
            case "daily_gift_proc" -> executeDailyGiftProc(level, player);
            case "open_broadcast_proc" -> executeOpenBroadcastProc(level, player);
            case "open_player_proc" -> executeOpenPlayerProc(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Guardian Admin Boost
     * Trigger: on_gui_button_click
     * Applies speed, regeneration, and night vision with audio and chat feedback.
     */
    public static void executeGuardianBoost(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd0 = "effect give @p minecraft:speed 120 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd0);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd1 = "effect give @p minecraft:regeneration 120 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd1);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd2 = "effect give @p minecraft:night_vision 240 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd2);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Emerald Forge: Admin buffs activated."));
    }

    /**
     * Procedure: Save World Alert
     * Trigger: on_gui_button_click
     * Saves the world and confirms completion with sound and chat alert.
     */
    public static void executeSaveWorldAlert(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd3 = "save-all".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd3);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Emerald Forge: World saved successfully."));
    }

    /**
     * Procedure: Clear Day Preset
     * Trigger: on_gui_button_click
     * Sets world time to day and clears weather with feedback.
     */
    public static void executeClearDayPreset(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd4 = "time set day".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd4);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd5 = "weather clear".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd5);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Emerald Forge: Time set to Day and Weather cleared."));
    }

    /**
     * Procedure: Welcome All Players
     * Trigger: on_gui_button_click
     * Plays a chime and shows a big Arabic welcome title to everyone.
     */
    public static void executeWelcomeAllProc(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd6 = "title @a title {\"text\":\"مرحبا بكم جميعا\",\"color\":\"green\",\"bold\":true}".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd6);
        }
        player.sendSystemMessage(Component.literal("تم إرسال رسالة الترحيب لجميع اللاعبين بنجاح"));
    }

    /**
     * Procedure: Server Maintenance Alert
     * Trigger: on_command_executed
     * Rings a bell and shows a red maintenance title across the server.
     */
    public static void executeServerAlertProc(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd7 = "title @a title {\"text\":\"تنبيه هام من الإدارة\",\"color\":\"red\",\"bold\":true}".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd7);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd8 = "say تنبيه هام من الإدارة لجميع اللاعبين في السيرفر".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd8);
        }
    }

    /**
     * Procedure: Player Daily Gift
     * Trigger: on_gui_button_click
     * Rewards the player with emeralds and a golden apple.
     */
    public static void executeDailyGiftProc(Level level, ServerPlayer player) {
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 2);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم استلام هديتك اليومية بنجاح"));
    }

    /**
     * Procedure: Open Broadcast Panel
     * Trigger: on_item_right_click
     * Opens the Arabic server broadcast GUI with a chime.
     */
    public static void executeOpenBroadcastProc(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        ModPayloads.sendOpenGui(player, "ar_broadcast_gui");
    }

    /**
     * Procedure: Open Player Hub
     * Trigger: on_item_right_click
     * Opens the Arabic player hub GUI with an amethyst chime.
     */
    public static void executeOpenPlayerProc(Level level, ServerPlayer player) {
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        ModPayloads.sendOpenGui(player, "ar_player_hub");
    }
}
