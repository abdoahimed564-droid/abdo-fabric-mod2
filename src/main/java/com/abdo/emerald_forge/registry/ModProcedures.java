package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ModProcedures {
    private record ScheduledTask(int ticksRemaining, Runnable task) {}
    private record SavedPos(double x, double y, double z) {}

    private static final List<ScheduledTask> PENDING_TASKS = new ArrayList<>();
    private static final Map<UUID, SavedPos> PLAYER_HOMES = new ConcurrentHashMap<>();
    private static final Map<String, SavedPos> WARP_POINTS = Map.of(
            "spawn", new SavedPos(0.5, 100.0, 0.5),
            "base",  new SavedPos(120.5, 72.0, -80.5),
            "mine",  new SavedPos(-64.5, 18.0, 64.5),
            "farm",  new SavedPos(200.5, 68.0, 140.5),
            "arena", new SavedPos(0.5, 85.0, -220.5),
            "tower", new SavedPos(-180.5, 128.0, -180.5)
    );

    public static void registerEvents() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (PENDING_TASKS.isEmpty()) return;
            List<ScheduledTask> copy = new ArrayList<>(PENDING_TASKS);
            PENDING_TASKS.clear();
            Iterator<ScheduledTask> it = copy.iterator();
            while (it.hasNext()) {
                ScheduledTask task = it.next();
                if (task.ticksRemaining() <= 1) {
                    task.task().run();
                } else {
                    PENDING_TASKS.add(new ScheduledTask(task.ticksRemaining() - 1, task.task()));
                }
            }
        });
    }

    public static void scheduleTicks(Level level, int ticks, Runnable task) {
        if (!level.isClientSide()) {
            PENDING_TASKS.add(new ScheduledTask(Math.max(1, ticks), task));
        }
    }

    private static void runServerCommand(MinecraftServer server, String command) {
        server.getCommands().performPrefixedCommand(
                server.createCommandSourceStack().withSuppressedOutput(),
                command
        );
    }

    private static void applyEffect(MinecraftServer server, ServerPlayer target, String effectId, int seconds, int amplifier) {
        String name = target.getName().getString();
        runServerCommand(server, "effect give " + name + " " + effectId + " " + seconds + " " + amplifier);
    }

    public static void executeAction(String actionId, String data, Level level, ServerPlayer actor) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        MinecraftServer server = serverLevel.getServer();

        ServerPlayer target = actor;
        if (data != null && !data.isBlank() && !actionId.startsWith("tp_coords")) {
            ServerPlayer found = server.getPlayerList().getPlayerByName(data.trim());
            if (found != null) {
                target = found;
            }
        }

        if (actionId.startsWith("warp_")) {
            String key = actionId.substring("warp_".length());
            SavedPos warp = WARP_POINTS.get(key);
            if (warp != null) {
                target.teleportTo(serverLevel, warp.x(), warp.y(), warp.z(), Set.of(), target.getYRot(), target.getXRot(), false);
                spawnBurst(serverLevel, target.position().add(0, 1, 0), 20);
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.warp_ok", key));
            }
            return;
        }

        switch (actionId) {
            case "open_hub_request" -> ModPayloads.sendOpenGui(actor, "hub_gui", 0);
            case "wand_pulse" -> executeWandPulse(serverLevel, actor);
            case "heal_feed" -> {
                target.setHealth(target.getMaxHealth());
                target.getFoodData().setFoodLevel(20);
                target.getFoodData().setSaturation(20f);
                applyEffect(server, target, "minecraft:regeneration", 8, 2);
                applyEffect(server, target, "minecraft:absorption", 20, 1);
                spawnBurst(serverLevel, target.position().add(0, 1, 0), 24);
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.healed", target.getName().getString()));
            }
            case "toggle_fly" -> {
                boolean allow = !target.getAbilities().mayfly;
                target.getAbilities().mayfly = allow;
                if (!allow) target.getAbilities().flying = false;
                target.onUpdateAbilities();
                actor.sendOverlayMessage(Component.translatable(
                        allow ? "msg.emerald_forge.fly_on" : "msg.emerald_forge.fly_off",
                        target.getName().getString()
                ));
            }
            case "super_buff" -> {
                applyEffect(server, target, "minecraft:speed", 60, 2);
                applyEffect(server, target, "minecraft:strength", 60, 2);
                applyEffect(server, target, "minecraft:night_vision", 120, 0);
                applyEffect(server, target, "minecraft:fire_resistance", 120, 0);
                spawnBurst(serverLevel, target.position().add(0, 1, 0), 35);
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.buffed", target.getName().getString()));
            }
            case "tp_spawn" -> {
                SavedPos spawn = WARP_POINTS.get("spawn");
                target.teleportTo(serverLevel, spawn.x(), spawn.y(), spawn.z(), Set.of(), target.getYRot(), target.getXRot(), false);
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.tp_spawn"));
            }
            case "set_home" -> {
                PLAYER_HOMES.put(actor.getUUID(), new SavedPos(actor.getX(), actor.getY(), actor.getZ()));
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.home_saved"));
            }
            case "tp_home" -> {
                SavedPos pos = PLAYER_HOMES.get(actor.getUUID());
                if (pos == null) {
                    actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.no_home"));
                    return;
                }
                actor.teleportTo(serverLevel, pos.x(), pos.y(), pos.z(), Set.of(), actor.getYRot(), actor.getXRot(), false);
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.tp_home"));
            }
            case "tp_coords" -> {
                try {
                    String[] parts = data.split(",");
                    double x = Double.parseDouble(parts[0].trim());
                    double y = Double.parseDouble(parts[1].trim());
                    double z = Double.parseDouble(parts[2].trim());
                    actor.teleportTo(serverLevel, x, y, z, Set.of(), actor.getYRot(), actor.getXRot(), false);
                    actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.tp_coords", (int) x, (int) y, (int) z));
                } catch (Exception e) {
                    actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.bad_coords"));
                }
            }
            case "time_day" -> {
                runServerCommand(server, "time set day");
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.time_day"));
            }
            case "time_night" -> {
                runServerCommand(server, "time set night");
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.time_night"));
            }
            case "weather_clear" -> {
                runServerCommand(server, "weather clear");
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.weather_clear"));
            }
            case "weather_storm" -> {
                runServerCommand(server, "weather thunder");
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.weather_storm"));
            }
            case "clear_items" -> {
                runServerCommand(server, "kill @e[type=item]");
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.items_cleared"));
            }
            case "give_kit_admin" -> {
                giveOrDrop(actor, new ItemStack(ModItems.ADMIN_WAND));
                giveOrDrop(actor, new ItemStack(ModItems.WARP_SCROLL, 6));
                giveOrDrop(actor, new ItemStack(ModBlocks.NEON_CORE_BLOCK.asItem(), 4));
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.kit_given"));
            }
            case "give_kit_emerald" -> {
                giveOrDrop(actor, new ItemStack(Items.EMERALD_BLOCK, 8));
                giveOrDrop(actor, new ItemStack(Items.DIAMOND, 32));
                actor.sendOverlayMessage(Component.translatable("msg.emerald_forge.kit_given"));
            }
            default -> {}
        }
    }

    public static void executeWandPulse(ServerLevel level, ServerPlayer player) {
        boolean sneaking = player.isShiftKeyDown();
        player.sendSystemMessage(Component.translatable(
                sneaking ? "msg.emerald_forge.wand_sneak" : "msg.emerald_forge.wand_pulse"
        ));
        level.playSound(
                null,
                player.blockPosition(),
                SoundEvent.createVariableRangeEvent(Identifier.parse("minecraft:entity.experience_orb.pickup")),
                SoundSource.PLAYERS,
                1.0f,
                sneaking ? 1.55f : 1.15f
        );
        spawnBurst(level, player.position().add(0, 1.0, 0), sneaking ? 32 : 16);
        giveOrDrop(player, new ItemStack(Items.EMERALD, sneaking ? 3 : 1));
    }

    private static void spawnBurst(ServerLevel level, Vec3 pos, int count) {
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.x, pos.y, pos.z, count, 0.65, 0.65, 0.65, 0.08);
        level.sendParticles(ParticleTypes.END_ROD, pos.x, pos.y, pos.z, count / 2, 0.45, 0.45, 0.45, 0.04);
    }

    private static void giveOrDrop(ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            Containers.dropItemStack(player.level(), player.getX(), player.getY(), player.getZ(), stack);
        }
    }
}
