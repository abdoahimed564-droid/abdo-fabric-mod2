package com.abdo.emerald_forge.item;

import com.abdo.emerald_forge.network.ModPayloads;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.List;

public class WarpScrollItem extends Item {
    public WarpScrollItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity serverPlayer && serverPlayer.getServer() != null) {
            String cmd = "tp @p 0 100 0".replace("@p", serverPlayer.getName().getString()).replace("%player%", serverPlayer.getName().getString());
            serverPlayer.getServer().getCommandManager().executeWithPrefix(serverPlayer.getServer().getCommandSource().withSilent(), cmd);
            String cmd = "title @p actionbar {\"text\":\"Warped to Hub Spawn!\",\"color\":\"aqua\"}".replace("@p", serverPlayer.getName().getString()).replace("%player%", serverPlayer.getName().getString());
            serverPlayer.getServer().getCommandManager().executeWithPrefix(serverPlayer.getServer().getCommandSource().withSilent(), cmd);
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return super.hasGlint(stack);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal("Teleports %player% to spawn coordinates").formatted(Formatting.AQUA));
    }
}
