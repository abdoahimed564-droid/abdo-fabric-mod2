package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.HubGuiScreen;
import com.abdo.emerald_forge.client.gui.MenuGui2Screen;
import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class EmeraldforgeModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            context.client().execute(() -> {
                var client = context.client();
                switch (payload.guiId()) {
                    case "hub_gui" -> client.gui.setScreen(new HubGuiScreen());
                    case "menu_gui_2" -> client.gui.setScreen(new MenuGui2Screen());
                    default -> {}
                }
            });
        });
    }
}
