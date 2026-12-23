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
                    Commands.literal("abdo")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "hub_gui");
                            return 1;
                        })
                        .then(Commands.literal("menu")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "hub_gui");
                                return 1;
                            })
                        )
                        .then(Commands.literal("heal")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @p minecraft:regeneration 5 2".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @p minecraft:saturation 1 5".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                return 1;
                            })
                        )
                        .then(Commands.literal("ping")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                player.sendOverlayMessage(Component.literal("Emerald Forge is active on Fabric!"));
                                return 1;
                            })
                        )
            );

            dispatcher.register(
                    Commands.literal("warp")
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "warp_menu_gui");
                            return 1;
                        })
                        .then(Commands.literal("spawn")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "tp @p 0 100 0".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                return 1;
                            })
                        )
            );
        });
    }
}
