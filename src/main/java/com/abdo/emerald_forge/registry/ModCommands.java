package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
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
                                    .then(Commands.literal("2")
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                ModPayloads.sendOpenGui(player, "menu_gui_2");
                                                return 1;
                                            })
                                    )
                            )
                            .then(Commands.literal("heal")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        String name = player.getName().getString();
                                        var srv = ctx.getSource().getServer();
                                        var src = srv.createCommandSourceStack().withSuppressedOutput();
                                        srv.getCommands().performPrefixedCommand(src, "effect give " + name + " minecraft:regeneration 5 2");
                                        srv.getCommands().performPrefixedCommand(src, "effect give " + name + " minecraft:saturation 1 5");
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
        });
    }
}
