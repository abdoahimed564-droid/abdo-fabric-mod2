package com.abdo.emerald_forge.block;

import com.abdo.emerald_forge.network.ModPayloads;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class NeonCoreBlockBlock extends Block {
    public NeonCoreBlockBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer && level instanceof ServerLevel serverLevel) {
            if (player.isShiftKeyDown()) {
                ModPayloads.sendOpenGui(serverPlayer, "hub_gui", 0);
            } else {
                ModProcedures.executeWandPulse(serverLevel, serverPlayer);
            }
        }
        return InteractionResult.SUCCESS;
    }
}
