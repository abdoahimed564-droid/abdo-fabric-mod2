// >>> FILE: src/main/java/com/abdo/emerald_forge/registry/ModCommands.java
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
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "hub_gui", 0);
                                return 1;
                            })
                            .then(Commands.literal("menu")
                                    .executes(ctx -> {
                                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        ModPayloads.sendOpenGui(player, "hub_gui", 0);
                                        return 1;
                                    })
                                    .then(Commands.literal("control")
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                ModPayloads.sendOpenGui(player, "hub_gui", 0);
                                                return 1;
                                            })
                                    )
                                    .then(Commands.literal("warp")
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                ModPayloads.sendOpenGui(player, "hub_gui", 1);
                                                return 1;
                                            })
                                    )
                                    .then(Commands.literal("world")
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                ModPayloads.sendOpenGui(player, "hub_gui", 2);
                                                return 1;
                                            })
                                    )
                                    .then(Commands.literal("kits")
                                            .executes(ctx -> {
                                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                                ModPayloads.sendOpenGui(player, "hub_gui", 3);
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
}
// <<< END FILE
