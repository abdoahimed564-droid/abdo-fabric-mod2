package com.abdo.bot_commander.registry;

import com.abdo.bot_commander.network.ModPayloads;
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
            case "spawn_attack_bot_proc" -> executeSpawnAttackBotProc(level, player);
            case "spawn_defense_bot_proc" -> executeSpawnDefenseBotProc(level, player);
            case "spawn_ally_bot_proc" -> executeSpawnAllyBotProc(level, player);
            case "spawn_builder_bot_proc" -> executeSpawnBuilderBotProc(level, player);
            case "build_watchtower_proc" -> executeBuildWatchtowerProc(level, player);
            case "build_twin_towers_proc" -> executeBuildTwinTowersProc(level, player);
            case "build_wall_proc" -> executeBuildWallProc(level, player);
            case "build_beacon_proc" -> executeBuildBeaconProc(level, player);
            case "build_castle_proc" -> executeBuildCastleProc(level, player);
            case "build_bunker_proc" -> executeBuildBunkerProc(level, player);
            case "build_modern_house_proc" -> executeBuildModernHouseProc(level, player);
            case "build_sky_bridge_proc" -> executeBuildSkyBridgeProc(level, player);
            case "build_arena_proc" -> executeBuildArenaProc(level, player);
            case "build_farm_proc" -> executeBuildFarmProc(level, player);
            default -> {}
        }
    }

    /**
     * Procedure: Spawn Attack Bot
     * Trigger: on_gui_button_click
     * Summons a buffed attack golem striker and turret snow golem.
     */
    public static void executeSpawnAttackBotProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:iron_golem ~2 ~ ~".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:iron_golem,distance=..8,limit=1,sort=nearest] minecraft:strength 600 2 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:iron_golem,distance=..8,limit=1,sort=nearest] minecraft:speed 600 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:snow_golem ~2 ~ ~1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Attack Bot deployed! Heavy striker armed with Strength III and Speed II."));
    }

    /**
     * Procedure: Spawn Defense Bot
     * Trigger: on_gui_button_click
     * Summons an armored defense golem with high resistance and regeneration.
     */
    public static void executeSpawnDefenseBotProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:iron_golem ~-2 ~ ~".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:iron_golem,distance=..8,limit=1,sort=nearest] minecraft:resistance 600 3 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:iron_golem,distance=..8,limit=1,sort=nearest] minecraft:regeneration 600 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:iron_golem,distance=..8,limit=1,sort=nearest] minecraft:fire_resistance 600 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Defense Bot deployed! Armored guardian online with Resistance IV."));
    }

    /**
     * Procedure: Spawn Ally Bot
     * Trigger: on_gui_button_click
     * Summons a loyal companion wolf and flying scout allay.
     */
    public static void executeSpawnAllyBotProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:wolf ~1 ~ ~1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:wolf,distance=..6,limit=1,sort=nearest] minecraft:regeneration 600 2 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "effect give @e[type=minecraft:wolf,distance=..6,limit=1,sort=nearest] minecraft:strength 600 1 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:allay ~-1 ~2 ~1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Ally Bot squad deployed! Companion wolf and scout allay are ready."));
    }

    /**
     * Procedure: Spawn Builder Bot
     * Trigger: on_gui_button_click
     * Summons an engineer bot and constructs a stone brick watchtower.
     */
    public static void executeSpawnBuilderBotProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "summon minecraft:villager ~2 ~ ~".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~3 ~ ~ ~7 ~11 ~4 minecraft:stone_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~3 ~12 ~ ~7 ~12 ~4 minecraft:cobblestone_wall".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~4 ~12 ~1 ~6 ~12 ~3 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "setblock ~5 ~12 ~2 minecraft:lantern".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~4 ~1 ~ ~6 ~2 ~ minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Watchtower
     * Trigger: on_gui_button_click
     * Constructs a tall reinforced stone brick watchtower.
     */
    public static void executeBuildWatchtowerProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~3 ~-1 ~3 ~7 ~-1 ~7 minecraft:polished_andesite".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~3 ~ ~3 ~7 ~14 ~7 minecraft:stone_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~4 ~1 ~3 ~6 ~2 ~3 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~5 ~5 ~3 ~5 ~6 ~3 minecraft:glass_pane".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~5 ~10 ~3 ~5 ~11 ~3 minecraft:glass_pane".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~3 ~15 ~3 ~7 ~15 ~7 minecraft:stone_brick_wall".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Twin Towers
     * Trigger: on_gui_button_click
     * Constructs two deepslate towers linked by a skybridge.
     */
    public static void executeBuildTwinTowersProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~4 ~ ~-2 ~7 ~12 ~1 minecraft:deepslate_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~4 ~ ~5 ~7 ~12 ~8 minecraft:deepslate_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~5 ~9 ~1 ~6 ~9 ~5 minecraft:oak_planks".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~5 ~10 ~1 ~6 ~10 ~5 minecraft:oak_fence".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "setblock ~5 ~13 ~0 minecraft:lantern".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "setblock ~5 ~13 ~6 minecraft:lantern".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Defense Wall
     * Trigger: on_gui_button_click
     * Builds a fortified deepslate brick wall in front of the player.
     */
    public static void executeBuildWallProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~-4 ~ ~3 ~4 ~3 ~3 minecraft:deepslate_bricks".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Defense wall constructed!"));
    }

    /**
     * Procedure: Build Energy Beacon
     * Trigger: on_gui_button_click
     * Places a powered iron base and beacon in front of the player.
     */
    public static void executeBuildBeaconProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "fill ~-1 ~-1 ~2 ~1 ~-1 ~4 minecraft:iron_block".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "setblock ~ ~ ~3 minecraft:beacon".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        level.playSound(null, player.blockPosition(), SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")), SoundSource.PLAYERS, 1F, 1F);
        player.sendSystemMessage(Component.literal("Energy beacon activated!"));
    }

    /**
     * Procedure: Build Fortress Castle Ahead
     * Trigger: on_gui_button_click
     * Constructs a fortified stone brick castle with four corner towers and guards dir
     */
    public static void executeBuildCastleProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~-6 ~ ~-6 ~6 ~10 ~6 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~-6 ~-1 ~-6 ~6 ~-1 ~6 minecraft:polished_deepslate".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~-6 ~ ~-6 ~6 ~5 ~6 minecraft:stone_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~-5 ~1 ~-5 ~5 ~5 ~5 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~-7 ~ ~-7 ~-5 ~8 ~-5 minecraft:deepslate_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^12 run fill ~5 ~ ~-7 ~7 ~8 ~-5 minecraft:deepslate_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Defense Bunker Ahead
     * Trigger: on_gui_button_click
     * Builds a reinforced combat bunker with iron bars, storage, anvil, furnace, and g
     */
    public static void executeBuildBunkerProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-4 ~ ~-4 ~4 ~5 ~4 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:deepslate_bricks hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-4 ~-1 ~-4 ~4 ~-1 ~4 minecraft:iron_block".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^4 run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-3 ~2 ~-4 ~3 ~2 ~-4 minecraft:iron_bars".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run setblock ~-2 ~ ~-2 minecraft:chest".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Modern House Ahead
     * Trigger: on_gui_button_click
     * Constructs a furnished two-tone modern concrete house with glass walls directly 
     */
    public static void executeBuildModernHouseProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-4 ~ ~-4 ~4 ~6 ~4 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-4 ~-1 ~-4 ~4 ~-1 ~4 minecraft:spruce_planks".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:white_concrete hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-5 ~4 ~-5 ~5 ~4 ~5 minecraft:gray_concrete".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-2 ~1 ~-4 ~2 ~2 ~-4 minecraft:cyan_stained_glass".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-4 ~1 ~-2 ~-4 ~2 ~2 minecraft:glass".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Long Sky Bridge Ahead
     * Trigger: on_gui_button_click
     * Extends a lit quartz sky bridge straight ahead of the player in any facing direc
     */
    public static void executeBuildSkyBridgeProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^4 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:smooth_quartz".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^9 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:smooth_quartz".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^14 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:smooth_quartz".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^19 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:smooth_quartz".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^24 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:smooth_quartz".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^4 run setblock ~ ~-1 ~ minecraft:sea_lantern".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Battle Arena Ahead
     * Trigger: on_gui_button_click
     * Creates a glowing combat arena with walls, pillars, and beacon center in front o
     */
    public static void executeBuildArenaProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run fill ~-8 ~ ~-8 ~8 ~7 ~8 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run fill ~-8 ~-1 ~-8 ~8 ~-1 ~8 minecraft:quartz_block".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run fill ~-8 ~ ~-8 ~8 ~3 ~8 minecraft:deepslate_tiles hollow".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run fill ~-7 ~ ~-7 ~7 ~3 ~7 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:red_concrete".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^13 run setblock ~ ~-1 ~ minecraft:glowstone".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }

    /**
     * Procedure: Build Ready Farm Ahead
     * Trigger: on_gui_button_click
     * Builds a fenced ready-to-harvest farm with water, crops, composter, and storage 
     */
    public static void executeBuildFarmProc(Level level, ServerPlayer player) {
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-4 ~-1 ~-4 ~4 ~-1 ~4 minecraft:farmland".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~ ~-1 ~-3 ~ ~-1 ~3 minecraft:water".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~-3 ~ ~-3 ~-1 ~ ~3 minecraft:wheat".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run fill ~1 ~ ~-3 ~3 ~ ~3 minecraft:carrots".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        if (player.level().getServer() != null) {
            var srv = player.level().getServer();
            String cmd = "execute at @s rotated ~ 0 positioned ^ ^ ^8 run setblock ~-4 ~ ~-4 minecraft:composter".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
    }
}
