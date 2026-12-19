package com.abdo.crystal_miner;

import com.abdo.crystal_miner.network.ModPayloads;
import com.abdo.crystal_miner.registry.ModBlocks;
import com.abdo.crystal_miner.registry.ModCommands;
import com.abdo.crystal_miner.registry.ModItems;
import com.abdo.crystal_miner.registry.ModProcedures;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrystalminerpackMod implements ModInitializer {
    public static final String MOD_ID = "crystal_miner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) for Fabric MC 26.4", "Crystal Miner Pack", MOD_ID);
        ModPayloads.registerPayloads();
        ModBlocks.register();
        ModItems.register();
        ModCommands.register();
        ModProcedures.registerEvents();


    }
}
