package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("ef")
                            .then(Commands.literal("gui")
                                    .then(Commands.argument("panel", StringArgumentType.word())
                                            .executes(ctx -> {
                                                if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                                    String panel = StringArgumentType.getString(ctx, "panel");
                                                    ModPayloads.sendOpenGui(player, panel);
                                                    player.sendSystemMessage(Component.literal("Opening " + panel));
                                                }
                                                return 1;
                                            })))
                            .then(Commands.literal("pulse")
                                    .executes(ctx -> {
                                        if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                            ModProcedures.executeById("on_wand_use", player.level(), player);
                                        }
                                        return 1;
                                    }))
                            .then(Commands.literal("warp")
                                    .executes(ctx -> {
                                        if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                            ModProcedures.executeById("on_warp_scroll_use", player.level(), player);
                                        }
                                        return 1;
                                    }))
                            .then(Commands.literal("heal")
                                    .executes(ctx -> {
                                        if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                            ModProcedures.executeById("on_admin_heal", player.level(), player);
                                        }
                                        return 1;
                                    }))
                            .then(Commands.literal("kit")
                                    .executes(ctx -> {
                                        if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                            ModProcedures.executeById("on_give_starter_kit", player.level(), player);
                                        }
                                        return 1;
                                    }))
            );
        });
    }
}
