package com.abdo.server_master.registry;

import com.abdo.server_master.network.ModPayloads;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("servermenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "main_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("worldmenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "world_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("playermenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "player_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("gmmenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "gamemode_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("fxmenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "main_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("dashmenu")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "dash_settings_menu");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("dashfix")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("proc_look_dash_3d", player.level(), player);
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("dashlook")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "dash_look_menu");
                            return 1;
                        })
            );
        });
    }
}
