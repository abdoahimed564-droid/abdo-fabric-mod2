package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.HubGuiScreen;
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
                    case "hub_gui" -> client.gui.setScreen(new HubGuiScreen());
                    default -> {}
                }
            });
        });
    }
}
