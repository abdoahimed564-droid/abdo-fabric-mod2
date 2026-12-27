package com.abdo.server_master.registry;

import com.abdo.server_master.network.ModPayloads;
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
            case "proc_full_heal" -> executeProcFullHeal(level, player);
            case "proc_heal_all" -> executeProcHealAll(level, player);
            case "proc_admin_kit" -> executeProcAdminKit(level, player);
            case "proc_give_reward" -> executeProcGiveReward(level, player);
            case "proc_broadcast_hi" -> executeProcBroadcastHi(level, player);
            case "proc_broadcast_event" -> executeProcBroadcastEvent(level, player);
            case "proc_dash_boost" -> executeProcDashBoost(level, player);
            case "proc_dash_set_4" -> executeProcDashSet4(level, player);
            case "proc_dash_set_8" -> executeProcDashSet8(level, player);
            case "proc_dash_set_14" -> executeProcDashSet14(level, player);
            case "proc_dash_set_22" -> executeProcDashSet22(level, player);
            case "proc_dash_safe_on" -> executeProcDashSafeOn(level, player);
            case "procedure_13" -> executeProcedure13(level, player);
            case "proc_full_heal_2" -> executeProcFullHeal2(level, player);
            case "proc_heal_all_2" -> executeProcHealAll2(level, player);
            case "proc_admin_kit_2" -> executeProcAdminKit2(level, player);
            case "proc_give_reward_2" -> executeProcGiveReward2(level, player);
            case "proc_broadcast_hi_2" -> executeProcBroadcastHi2(level, player);
            case "proc_broadcast_event_2" -> executeProcBroadcastEvent2(level, player);
            case "proc_full_heal_3" -> executeProcFullHeal3(level, player);
            case "proc_heal_all_3" -> executeProcHealAll3(level, player);
            case "proc_admin_kit_3" -> executeProcAdminKit3(level, player);
            case "proc_give_reward_3" -> executeProcGiveReward3(level, player);
            case "proc_broadcast_hi_3" -> executeProcBroadcastHi3(level, player);
            case "proc_broadcast_event_3" -> executeProcBroadcastEvent3(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Full Heal Self
     * Trigger: on_gui_button_click
     * Restores health and hunger for the executing player
     */
    public static void executeProcFullHeal(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:instant_health 1 5 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:saturation 5 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم شفاؤك وإشباعك بالكامل!"));
    }

    /**
     * Procedure: Heal All Players
     * Trigger: on_command_executed
     * Heals and feeds every player on the server
     */
    public static void executeProcHealAll(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:instant_health 1 5 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:saturation 5 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say تم شفاء وإشباع جميع اللاعبين في السيرفر!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Admin Kit
     * Trigger: on_gui_button_click
     * Gives the player the Server Master admin equipment
     */
    public static void executeProcAdminKit(Level level, ServerPlayer player) {
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 16);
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
        player.sendSystemMessage(Component.literal("تم إعطاؤك طقم الأدمِن الكامل!"));
    }

    /**
     * Procedure: Give Server Rewards
     * Trigger: on_gui_button_click
     * Rewards every player online with diamonds and apples
     */
    public static void executeProcGiveReward(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "give @a minecraft:diamond 16".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "give @a server_master:vip_apple 4".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say تم توزيع هدايا خاصة على جميع اللاعبين!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Broadcast Welcome
     * Trigger: on_gui_button_click
     * Sends a friendly Arabic welcome announcement
     */
    public static void executeProcBroadcastHi(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say أهلاً وسهلاً بكم في السيرفر! نتمنى لكم وقتاً ممتعاً.".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
    }

    /**
     * Procedure: Broadcast Event
     * Trigger: on_gui_button_click
     * Announces a server event to all players
     */
    public static void executeProcBroadcastEvent(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say إعلان هام: ستبدأ فعالية ومسابقة كبرى الآن! استعدوا جميعاً.".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "title @a title {\"text\":\"بدأت الفعالية!\",\"color\":\"gold\"}".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Directional Dash Boost
     * Trigger: on_item_right_click
     * Launches the player in the exact direction they are looking based on configured 
     */
    public static void executeProcDashBoost(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_power dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_safe dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_fx dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute unless score @s dash_power matches 1.. run scoreboard players set @s dash_power 8".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute unless score @s dash_safe matches 0..1 run scoreboard players set @s dash_safe 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute unless score @s dash_fx matches 0..1 run scoreboard players set @s dash_fx 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Set Dash Power Light
     * Trigger: on_gui_button_click
     * Sets dash boost distance to 4 blocks.
     */
    public static void executeProcDashSet4(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_power dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard players set @s dash_power 4".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم ضبط قوة الدفعة: خفيفة (4 بلوكات)"));
    }

    /**
     * Procedure: Set Dash Power Medium
     * Trigger: on_gui_button_click
     * Sets dash boost distance to 8 blocks.
     */
    public static void executeProcDashSet8(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_power dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard players set @s dash_power 8".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم ضبط قوة الدفعة: متوسطة (8 بلوكات)"));
    }

    /**
     * Procedure: Set Dash Power Strong
     * Trigger: on_gui_button_click
     * Sets dash boost distance to 14 blocks.
     */
    public static void executeProcDashSet14(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_power dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard players set @s dash_power 14".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم ضبط قوة الدفعة: قوية (14 بلوكة)"));
    }

    /**
     * Procedure: Set Dash Power Super
     * Trigger: on_gui_button_click
     * Sets dash boost distance to 22 blocks.
     */
    public static void executeProcDashSet22(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_power dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard players set @s dash_power 22".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم ضبط قوة الدفعة: خارقة (22 بلوكة)"));
    }

    /**
     * Procedure: Enable Dash Slow Falling
     * Trigger: on_gui_button_click
     * Enables brief slow falling after dashing.
     */
    public static void executeProcDashSafeOn(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard objectives add dash_safe dummy".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "scoreboard players set @s dash_safe 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("تم تشغيل الهبوط البطيء بعد الدفعة"));
    }

    /**
     * Procedure: New Procedure 13
     * Trigger: on_player_join
     * Runs custom Fabric server-side actions.
     */
    public static void executeProcedure13(Level level, ServerPlayer player) {
        player.sendOverlayMessage(Component.literal("Procedure executed!"));
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
    }

    /**
     * Procedure: Full Heal Self
     * Trigger: on_gui_button_click
     * Fully restores player health and hunger
     */
    public static void executeProcFullHeal2(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:instant_health 1 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:saturation 1 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        player.sendSystemMessage(Component.literal("Full health and hunger restored!"));
    }

    /**
     * Procedure: Heal All Players
     * Trigger: on_gui_button_click
     * Heals every player on the server
     */
    public static void executeProcHealAll2(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:instant_health 1 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:saturation 1 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say All players have been healed!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Give Admin Kit
     * Trigger: on_gui_button_click
     * Gives core Server Master tools
     */
    public static void executeProcAdminKit2(Level level, ServerPlayer player) {
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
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
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        player.sendSystemMessage(Component.literal("Admin kit delivered!"));
    }

    /**
     * Procedure: Give Reward
     * Trigger: on_gui_button_click
     * Gives diamonds and master apples
     */
    public static void executeProcGiveReward2(Level level, ServerPlayer player) {
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 8);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 4);
            if (!player.getInventory().add(giveStack)) {
                Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), giveStack);
            }
        }
        player.sendSystemMessage(Component.literal("Reward items given!"));
    }

    /**
     * Procedure: Broadcast Welcome
     * Trigger: on_gui_button_click
     * Sends a welcome message to chat
     */
    public static void executeProcBroadcastHi2(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say Welcome to the server! Have fun!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Broadcast Event
     * Trigger: on_gui_button_click
     * Announces a server event
     */
    public static void executeProcBroadcastEvent2(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say A special server event is starting now!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Full Heal Self
     * Trigger: on_gui_button_click
     * Restores health and hunger for the executing player
     */
    public static void executeProcFullHeal3(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:instant_health 1 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @s minecraft:saturation 1 5 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        player.sendSystemMessage(Component.literal("تم شفاؤك بالكامل!"));
    }

    /**
     * Procedure: Heal All Players
     * Trigger: on_gui_button_click
     * Restores health and hunger for all online players
     */
    public static void executeProcHealAll3(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:instant_health 1 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @a minecraft:saturation 1 5 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say تم شفاء جميع اللاعبين في السيرفر!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Give Admin Kit
     * Trigger: on_gui_button_click
     * Gives the core Server Master tools to the player
     */
    public static void executeProcAdminKit3(Level level, ServerPlayer player) {
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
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
        {
            Item giveTarget = BuiltInRegistries.ITEM.getValue(Identifier.parse("minecraft:emerald"));
            ItemStack giveStack = new ItemStack(giveTarget, 1);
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
    }

    /**
     * Procedure: Give Reward To All
     * Trigger: on_gui_button_click
     * Rewards every player with diamonds and golden apples
     */
    public static void executeProcGiveReward3(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "give @a minecraft:diamond 5".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "give @a minecraft:golden_apple 3".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say مبروك! تم توزيع مكافأة على جميع اللاعبين!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Broadcast Welcome
     * Trigger: on_gui_button_click
     * Broadcasts a friendly Arabic welcome message
     */
    public static void executeProcBroadcastHi3(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say أهلاً وسهلاً بالجميع في السيرفر! نتمنى لكم وقتاً ممتعاً.".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Broadcast Event
     * Trigger: on_gui_button_click
     * Broadcasts an event announcement
     */
    public static void executeProcBroadcastEvent3(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "say انتباه! فعالية جديدة ستبدأ الآن، استعدوا!".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }
}
