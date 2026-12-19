// أضف هذه الدوال والحقل داخل ModProcedures:
    private static final ThreadLocal<Boolean> BREAKING_5X5 = ThreadLocal.withInitial(() -> false);

    public static void breakArea5x5(ServerLevel level, ServerPlayer player, net.minecraft.core.BlockPos origin, net.minecraft.world.level.block.state.BlockState originState) {
        if (BREAKING_5X5.get()) {
            return;
        }
        BREAKING_5X5.set(true);
        try {
            int brokenCount = 0;
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    if (dx == 0 && dz == 0) {
                        continue;
                    }
                    net.minecraft.core.BlockPos targetPos = origin.offset(dx, 0, dz);
                    net.minecraft.world.level.block.state.BlockState targetState = level.getBlockState(targetPos);
                    if (targetState.isAir()) {
                        continue;
                    }
                    float hardness = targetState.getDestroySpeed(level, targetPos);
                    if (hardness < 0f || targetState.is(net.minecraft.world.level.block.Blocks.BEDROCK)) {
                        continue;
                    }
                    if (level.destroyBlock(targetPos, true, player)) {
                        brokenCount++;
                    }
                }
            }
            if (brokenCount > 0) {
                spawnBurst(level, net.minecraft.world.phys.Vec3.atCenterOf(origin), 18);
                player.sendOverlayMessage(Component.translatable("msg.emerald_forge.pickaxe_5x5", brokenCount + 1));
            }
        } finally {
            BREAKING_5X5.set(false);
        }
    }
