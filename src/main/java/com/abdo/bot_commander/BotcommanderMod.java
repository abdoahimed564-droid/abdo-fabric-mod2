package com.abdo.bot_commander;

import com.abdo.bot_commander.network.ModPayloads;
import com.abdo.bot_commander.registry.ModBlocks;
import com.abdo.bot_commander.registry.ModCommands;
import com.abdo.bot_commander.registry.ModItems;
import com.abdo.bot_commander.registry.ModProcedures;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BotcommanderMod implements ModInitializer {
    public static final String MOD_ID = "bot_commander";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} ({}) for Fabric MC 26.4", "Bot Commander", MOD_ID);
        ModPayloads.registerPayloads();
        ModBlocks.register();
        ModItems.register();
        ModCommands.register();
        ModProcedures.registerEvents();


    }
}
