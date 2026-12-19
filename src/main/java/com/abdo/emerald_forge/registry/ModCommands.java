package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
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
                                    .then(registerWarpLiteral("spawn"))
                                    .then(registerWarpLiteral("base"))
                                    .then(registerWarpLiteral("mine"))
                                    .then(registerWarpLiteral("farm"))
                                    .then(registerWarpLiteral("arena"))
                                    .then(registerWarpLiteral("tower"))
                            )
                            .then(Commands.literal("heal")
                                    .executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "heal_feed"))
                            )
                            .then(Commands.literal("sethome")
                                    .executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "set_home"))
                            )
                            .then(Commands.literal("home")
                                    .executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "tp_home"))
                            )
                            .then(Commands.literal("kit")
                                    .then(Commands.literal("admin").executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "give_kit_admin")))
                                    .then(Commands.literal("emerald").executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "give_kit_emerald")))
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

    private static LiteralArgumentBuilder<CommandSourceStack> registerWarpLiteral(String place) {
        return Commands.literal(place).executes(ctx -> runAction(ctx.getSource().getPlayerOrException(), "warp_" + place));
    }

    private static int runAction(ServerPlayer player, String actionId) {
        ModProcedures.executeAction(actionId, "", player.level(), player);
        return 1;
    }

    private static int openTab(ServerPlayer player, int tab) {
        ModPayloads.sendOpenGui(player, "hub_gui", tab);
        return 1;
    }
}
