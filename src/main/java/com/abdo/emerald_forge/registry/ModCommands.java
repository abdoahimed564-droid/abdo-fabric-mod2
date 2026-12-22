package com.abdo.emerald_forge.registry;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.item.AdminToolItem;
import com.abdo.emerald_forge.network.ModPayloads;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;

public class ModCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            // ============ أمر abdo الأصلي ============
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
                                ModPayloads.sendOpenGui(player, "hub_gui");
                                return 1;
                            })
                        )
                        .then(Commands.literal("heal")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(
                                    ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(),
                                    "effect give @p minecraft:regeneration 5 2".replace("@p", player.getName().getString())
                                );
                                ctx.getSource().getServer().getCommands().performPrefixedCommand(
                                    ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(),
                                    "effect give @p minecraft:saturation 1 5".replace("@p", player.getName().getString())
                                );
                                return 1;
                            })
                        )
                        .then(Commands.literal("ping")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                player.sendOverlayMessage(Component.literal("§aEmerald Forge نشط على Fabric!"));
                                return 1;
                            })
                        )
            );

            // ============ أمر abdo2 الأصلي ============
            dispatcher.register(
                    Commands.literal("abdo2")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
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
                                String name = player.getName().getString();
                                String[] cmds = {
                                    "effect give @s minecraft:resistance 300 4 true",
                                    "effect give @s minecraft:absorption 300 4 true",
                                    "effect give @s minecraft:regeneration 300 4 true",
                                    "effect give @s minecraft:health_boost 300 4 true",
                                    "effect give @s minecraft:fire_resistance 300 0 true",
                                    "effect give @s minecraft:water_breathing 300 0 true",
                                    "effect give @s minecraft:instant_health 1 10 true",
                                    "effect give @s minecraft:speed 300 4 true",
                                    "effect give @s minecraft:jump_boost 300 2 true",
                                    "effect give @s minecraft:dolphins_grace 300 2 true",
                                    "effect give @s minecraft:slow_falling 300 0 true",
                                    "effect give @s minecraft:night_vision 300 0 true",
                                    "effect give @s minecraft:haste 300 4 true",
                                    "effect give @s minecraft:strength 300 4 true",
                                    "give @s emerald_forge:pickaxe_3 1",
                                    "give @s emerald_forge:wand_4 1",
                                    "give @s emerald_forge:warp_scroll 6"
                                };
                                for (String cmd : cmds) {
                                    ctx.getSource().getServer().getCommands().performPrefixedCommand(
                                        ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(),
                                        cmd.replace("@s", name).replace("@p", name).replace("%player%", name)
                                    );
                                }
                                return 1;
                            })
                        )
                        .then(Commands.literal("shop")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                ModPayloads.sendOpenGui(player, "shop_gui_3");
                                return 1;
                            })
                        )
            );

            // ============ الأمر الجديد: admin abdo ============
            dispatcher.register(
                    Commands.literal("admin")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                        .then(Commands.literal("abdo")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                giveAdminTool(player);
                                ModPayloads.sendOpenGui(player, "admin_panel");
                                player.sendSystemMessage(Component.literal("§6§l[Emerald Forge] §aتم منحك أداة الإدارة وفتح لوحة التحكم"));
                                return 1;
                            })
                            .then(Commands.literal("give")
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    giveAdminTool(player);
                                    player.sendSystemMessage(Component.literal("§6§l[Emerald Forge] §aتم منحك أداة الإدارة"));
                                    return 1;
                                })
                                .then(Commands.argument("target", EntityArgument.player())
                                    .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                                    .executes(ctx -> {
                                        ServerPlayer target = EntityArgument.getPlayer(ctx, "target");
                                        giveAdminTool(target);
                                        ctx.getSource().sendSuccess(() -> Component.literal("§aتم منح أداة الإدارة لـ " + target.getName().getString()), true);
                                        return 1;
                                    })
                                )
                            )
                            .then(Commands.literal("panel")
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    ModPayloads.sendOpenGui(player, "admin_panel");
                                    return 1;
                                })
                            )
                            .then(Commands.literal("reload")
                                .executes(ctx -> {
                                    ctx.getSource().getServer().getCommands().performPrefixedCommand(
                                        ctx.getSource().getServer().createCommandSourceStack().withSuppressedOutput(),
                                        "reload"
                                    );
                                    ctx.getSource().sendSuccess(() -> Component.literal("§aتم إعادة تحميل الموارد"), true);
                                    return 1;
                                })
                            )
                        )
            );

            // ============ أمر مختصر: /adminpanel ============
            dispatcher.register(
                    Commands.literal("adminpanel")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            giveAdminTool(player);
                            ModPayloads.sendOpenGui(player, "admin_panel");
                            return 1;
                        })
            );

            // ============ أمر: /efadmin (اختصار آخر) ============
            dispatcher.register(
                    Commands.literal("efadmin")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            giveAdminTool(player);
                            ModPayloads.sendOpenGui(player, "admin_panel");
                            return 1;
                        })
            );
        });
    }

    private static void giveAdminTool(ServerPlayer player) {
        ItemStack tool = new ItemStack(com.abdo.emerald_forge.registry.ModItems.ADMIN_TOOL);
        if (!player.getInventory().add(tool)) {
            Containers.dropItemStack(player.level(), player.getX(), player.getY(), player.getZ(), tool);
        }
    }
}
