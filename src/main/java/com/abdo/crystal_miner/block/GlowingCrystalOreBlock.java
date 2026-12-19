package com.abdo.crystal_miner.block;

import com.abdo.crystal_miner.registry.ModProcedures;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class GlowingCrystalOreBlock extends Block {
    public GlowingCrystalOreBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            // Right-click handler
            if (serverPlayer.level().getServer() != null) {
                var srv = serverPlayer.level().getServer();
                String cmd = "playsound minecraft:block.amethyst_block.chime master @p".replace("@p", serverPlayer.getName().getString());
                srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSuppressedOutput(), cmd);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            ModProcedures.executeCrystalQuarryBreak(level, serverPlayer);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}
