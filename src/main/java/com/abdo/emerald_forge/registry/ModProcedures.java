package com.abdo.emerald_forge.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Iterator;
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

    public static void tickTasks() {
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
    }

    public static void executeById(String procedureId, Level level, ServerPlayer player) {
        if (level.isClientSide() || player == null) {
            return;
        }
        switch (procedureId) {
            case "heal" -> {
                var srv = player.level().getServer();
                if (srv != null) {
                    String name = player.getName().getString();
                    srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "effect give " + name + " minecraft:regeneration 5 2");
                    srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), "effect give " + name + " minecraft:saturation 1 5");
                }
                player.sendOverlayMessage(Component.literal("تم العلاج بنجاح"));
            }
            default -> {}
        }
    }
}
