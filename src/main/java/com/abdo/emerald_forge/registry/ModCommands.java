package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("abdo")
                            .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                            .executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 0))
                            .then(Commands.literal("menu")
                                    .executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 0))
                                    .then(Commands.literal("control").executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 0)))
                                    .then(Commands.literal("warp").executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 1)))
                                    .then(Commands.literal("world").executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 2)))
                                    .then(Commands.literal("kits").executes(ctx -> openTab(ctx.getSource().getPlayerOrException(), 3)))
                                    .then(Commands.literal("2").executes(ctx -> {
                                        ModPayloads.sendOpenGui(ctx.getSource().getPlayerOrException(), "menu_gui_2", 0);
                                        return 1;
                                    }))
                            )
                            .then(Commands.literal("warp")
                                    .then(Commands.argument("place", StringArgumentType.word())
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                String place = StringArgumentType.getString(ctx, "place");
                                                ModProcedures.executeAction("warp_" + place, "", player.level(), player);
                                                return 1;
                                            })
                                    )
                            )
                            .then(Commands.literal("heal")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        ModProcedures.executeAction("heal_feed", "", player.level(), player);
                                        return 1;
                                    })
                            )
                            .then(Commands.literal("sethome")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        ModProcedures.executeAction("set_home", "", player.level(), player);
                                        return 1;
                                    })
                            )
                            .then(Commands.literal("home")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        ModProcedures.executeAction("tp_home", "", player.level(), player);
                                        return 1;
                                    })
                            )
                            .then(Commands.literal("kit")
                                    .then(Commands.argument("type", StringArgumentType.word())
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                String type = StringArgumentType.getString(ctx, "type");
                                                ModProcedures.executeAction("give_kit_" + type, "", player.level(), player);
                                                return 1;
                                            })
                                    )
                            )
                            .then(Commands.literal("ping")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        player.sendOverlayMessage(Component.translatable("msg.emerald_forge.ping"));
                                        return 1;
                                    })
                            )
            );
        });
    }

    private static int openTab(ServerPlayer player, int tab) {
        ModPayloads.sendOpenGui(player, "hub_gui", tab);
        return 1;
    }
}
