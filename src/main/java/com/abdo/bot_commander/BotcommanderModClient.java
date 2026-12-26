package com.abdo.bot_commander;

import com.abdo.bot_commander.client.gui.BotHubGuiArScreen;
import com.abdo.bot_commander.client.gui.BuilderGuiArScreen;
import com.abdo.bot_commander.client.gui.SquadOpsGuiArScreen;
import com.abdo.bot_commander.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class BotcommanderModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                if (client.gui == null) {
                    return;
                }
                switch (payload.guiId()) {
                    case "bot_hub_gui_ar" -> client.gui.setScreen(new BotHubGuiArScreen());
                    case "builder_gui_ar" -> client.gui.setScreen(new BuilderGuiArScreen());
                    case "squad_ops_gui_ar" -> client.gui.setScreen(new SquadOpsGuiArScreen());
                    default -> {}
                }
            });
        });
    }
}
