package com.abdo.crystal_miner.item;

import com.abdo.crystal_miner.network.ModPayloads;
import com.abdo.crystal_miner.registry.ModProcedures;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CrystalAxeItem extends Item {
    public CrystalAxeItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer && serverPlayer.level().getServer() != null) {
            var srv = serverPlayer.level().getServer();
            String cmd = "effect give @p minecraft:haste 60 1 true".replace("@p", serverPlayer.getName().getString()).replace("%player%", serverPlayer.getName().getString());
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
