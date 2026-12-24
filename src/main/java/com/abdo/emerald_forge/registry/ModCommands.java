package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("efadmin")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "emerald_panel");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("efworld")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "world_panel");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("efbuff")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("guardian_boost", player.level(), player);
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("menu")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "ar_player_hub");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("warps")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "ar_admin_hub");
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("healme")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @p minecraft:instant_health 1 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("feedme")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @p minecraft:saturation 5 2".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                            return 1;
                        })
            );

            dispatcher.register(
                    Commands.literal("gift")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModProcedures.executeById("daily_gift_proc", player.level(), player);
                            return 1;
                        })
            );
        });
    }
}
