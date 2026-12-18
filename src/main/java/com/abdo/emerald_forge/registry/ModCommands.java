package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    CommandManager.literal("abdo")
                        .requires(source -> source.hasPermissionLevel(2))
                        
                        .executes(ctx -> {
                            ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                            ModPayloads.sendOpenGui(player, "hub_gui");
                            return 1;
                        })
                        .then(CommandManager.literal("menu")
                            .executes(ctx -> {
                                ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                                ModPayloads.sendOpenGui(player, "hub_gui");
                                return 1;
                            })
                        )
                        .then(CommandManager.literal("heal")
                            .executes(ctx -> {
                                ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                                ctx.getSource().getServer().getCommandManager().executeWithPrefix(ctx.getSource().getServer().getCommandSource().withSilent(), "effect give @p minecraft:regeneration 5 2".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommandManager().executeWithPrefix(ctx.getSource().getServer().getCommandSource().withSilent(), "effect give @p minecraft:saturation 1 5".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                return 1;
                            })
                        )
                        .then(CommandManager.literal("ping")
                            .executes(ctx -> {
                                ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                                player.sendMessage(Text.literal("Emerald Forge is active on Fabric!"), true);
                                return 1;
                            })
                        )
            );
        });
    }
}
