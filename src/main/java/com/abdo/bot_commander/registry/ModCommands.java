package com.abdo.bot_commander.registry;

import com.abdo.bot_commander.network.ModPayloads;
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
                    Commands.literal("botgui")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "bot_hub_gui");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("buildtower")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("build_watchtower_proc", player.level(), player);
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("botsquad")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            player.sendSystemMessage(Component.literal("Activated botsquad!"));
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("botkit")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            player.sendSystemMessage(Component.literal("Activated botkit!"));
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("botguiar")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "bot_hub_gui_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("buildguiar")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "builder_gui_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("squadguiar")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "squad_ops_gui_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("megaar")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "mega_builds_gui_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("armyar")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "army_ops_gui_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("cityhub")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "structures_hub_ar");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("buildcastle")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("build_castle_proc", player.level(), player);
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("buildhouse")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("build_modern_house_proc", player.level(), player);
                            return 1;
                        })
            );
        });
    }
}