package com.abdo.emerald_forge;

import com.abdo.emerald_forge.network.ModPayloads;
import com.abdo.emerald_forge.registry.ModBlocks;
import com.abdo.emerald_forge.registry.ModCommands;
import com.abdo.emerald_forge.registry.ModCreativeTabs;
import com.abdo.emerald_forge.registry.ModItems;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmeraldforgeMod implements ModInitializer {
    public static final String MOD_ID = "emerald_forge";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) v1.1.0", "Emerald Forge", MOD_ID);
        ModPayloads.registerPayloads();
        ModBlocks.register();
        ModItems.register();
        ModCreativeTabs.register();
        ModCommands.register();
        ModProcedures.registerEvents();
    }
}
