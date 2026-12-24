package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.EmeraldPanelScreen;
import com.abdo.emerald_forge.client.gui.WorldPanelScreen;
import com.abdo.emerald_forge.client.gui.ArAdminHubScreen;
import com.abdo.emerald_forge.client.gui.ArBroadcastGuiScreen;
import com.abdo.emerald_forge.client.gui.ArServerGuiScreen;
import com.abdo.emerald_forge.client.gui.ArPlayerHubScreen;
import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class EmeraldforgeModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                if (client.gui == null) {
                    return;
                }
                switch (payload.guiId()) {
                    case "emerald_panel" -> client.gui.setScreen(new EmeraldPanelScreen());
                    case "world_panel" -> client.gui.setScreen(new WorldPanelScreen());
                    case "ar_admin_hub" -> client.gui.setScreen(new ArAdminHubScreen());
                    case "ar_broadcast_gui" -> client.gui.setScreen(new ArBroadcastGuiScreen());
                    case "ar_server_gui" -> client.gui.setScreen(new ArServerGuiScreen());
                    case "ar_player_hub" -> client.gui.setScreen(new ArPlayerHubScreen());
                    default -> {}
                }
            });
        });
    }
}
