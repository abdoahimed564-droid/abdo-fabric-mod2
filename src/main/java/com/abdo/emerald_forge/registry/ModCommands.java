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
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            ModPayloads.sendOpenGui(player, "hub_gui");
                            return 1;
                        })
                        .then(Commands.literal("menu")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "menu_gui_4");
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
                    Commands.literal("abdo2")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                        
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            // No command lines configured
                            return 1;
                        })
                        .then(Commands.literal("panel")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "admin_gui_1");
                                return 1;
                            })
                        )
                        .then(Commands.literal("tp")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "warp_gui_2");
                                return 1;
                            })
                        )
                        .then(Commands.literal("sudo")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:resistance 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:absorption 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:regeneration 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:health_boost 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:fire_resistance 300 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:water_breathing 300 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:instant_health 1 10 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:speed 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:jump_boost 300 2 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:dolphins_grace 300 2 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:slow_falling 300 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:night_vision 300 0 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:haste 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "effect give @s minecraft:strength 300 4 true".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "give @s emerald_forge:super_pickaxe_5x5 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "give @s emerald_forge:emerald_forge_totem 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "give @s emerald_forge:admin_wand 1".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(), "give @s emerald_forge:warp_scroll 6".replace("@p", player.getName().getString()).replace("%player%", player.getName().getString()));
                                return 1;
                            })
                        )
                        .then(Commands.literal("sub4")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "shop_gui_3");
                                return 1;
                            })
                        )
            );
        });
    }
}
