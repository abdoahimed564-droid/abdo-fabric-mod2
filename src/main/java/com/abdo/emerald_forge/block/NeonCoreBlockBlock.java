package com.abdo.emerald_forge.block;

import com.abdo.emerald_forge.registry.ModProcedures;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NeonCoreBlockBlock extends Block {
    public NeonCoreBlockBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient && player instanceof ServerPlayerEntity serverPlayer) {
            ModProcedures.executeOnWandUse(world, serverPlayer);

        }
        return ActionResult.SUCCESS;
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient && player instanceof ServerPlayerEntity serverPlayer) {
            // Break handler
        }
        return super.onBreak(world, pos, state, player);
    }
}
