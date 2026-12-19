package com.abdo.crystal_miner;

import com.abdo.crystal_miner.client.gui.CrystalMinerGuiScreen;
import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class CrystalminerpackModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                if (client.gui == null) {
                    return;
                }
                switch (payload.guiId()) {
                    case "crystal_miner_gui" -> client.gui.setScreen(new CrystalMinerGuiScreen());
                    default -> {}
                }
            });
        });
    }
}
