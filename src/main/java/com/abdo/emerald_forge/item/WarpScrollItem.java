package com.abdo.emerald_forge.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WarpScrollItem extends Item {
    public WarpScrollItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer && serverPlayer.level().getServer() != null) {
            var srv = serverPlayer.level().getServer();
            String name = serverPlayer.getName().getString();
            var src = srv.createCommandSourceStack().withSuppressedOutput();
            srv.getCommands().performPrefixedCommand(src, "tp " + name + " 0 100 0");
            srv.getCommands().performPrefixedCommand(src, "title " + name + " actionbar {\"text\":\"Warped to Hub Spawn!\",\"color\":\"aqua\"}");
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
