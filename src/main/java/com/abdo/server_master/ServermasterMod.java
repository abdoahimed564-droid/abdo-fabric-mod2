package com.abdo.server_master;

import com.abdo.server_master.network.ModPayloads;
import com.abdo.server_master.registry.ModBlocks;
import com.abdo.server_master.registry.ModCommands;
import com.abdo.server_master.registry.ModItems;
import com.abdo.server_master.registry.ModProcedures;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServermasterMod implements ModInitializer {
    public static final String MOD_ID = "server_master";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) for Fabric MC 26.2", "Server Master", MOD_ID);
        ModPayloads.registerPayloads();
        ModBlocks.register();
        ModItems.register();
        ModCommands.register();
        ModProcedures.registerEvents();
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> ModProcedures.executeProcedure13(handler.getPlayer().level(), handler.getPlayer()));

    }
}
