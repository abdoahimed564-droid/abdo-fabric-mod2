package com.abdo.crystal_miner;

import com.abdo.crystal_miner.client.gui.GiftControlGuiScreen;
import com.abdo.crystal_miner.client.gui.MiningBoostGuiScreen;
import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class CrystalminerModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                if (client.gui == null) {
                    return;
                }
                switch (payload.guiId()) {
                    case "gift_control_gui" -> client.gui.setScreen(new GiftControlGuiScreen());
                    case "mining_boost_gui" -> client.gui.setScreen(new MiningBoostGuiScreen());
                    default -> {}
                }
            });
        });
    }
}
