package com.abdo.emerald_forge;

import com.abdo.emerald_forge.network.ModPayloads;
import com.abdo.emerald_forge.registry.ModBlocks;
import com.abdo.emerald_forge.registry.ModCommands;
import com.abdo.emerald_forge.registry.ModItems;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmeraldforgeMod implements ModInitializer {
    public static final String MOD_ID = "emerald_forge";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) for Fabric MC 26.4", "Emerald Forge", MOD_ID);
        ModPayloads.registerPayloads();
        ModBlocks.register();
        ModItems.register();
        ModCommands.register();
        ModProcedures.registerEvents();

        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, damageSource, damageAmount) -> {
            if (entity instanceof ServerPlayer player) {
                return !ModProcedures.tryTriggerEternalTotem(player);
            }
            return true;
        });

        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
                if (serverPlayer.getMainHandItem().is(ModItems.SUPER_PICKAXE_5X5)) {
                    ModProcedures.breakArea5x5(serverLevel, serverPlayer, pos, state);
                }
            }
        });
    }
}
