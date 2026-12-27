package com.abdo.server_master;

import com.abdo.server_master.client.gui.MainMenuScreen;
import com.abdo.server_master.client.gui.WorldMenuScreen;
import com.abdo.server_master.client.gui.PlayerMenuScreen;
import com.abdo.server_master.client.gui.GamemodeMenuScreen;
import com.abdo.server_master.client.gui.DashSettingsMenuScreen;
import com.abdo.server_master.client.gui.DashLookMenuScreen;
import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class ServermasterModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                if (client.gui == null) {
                    return;
                }
                switch (payload.guiId()) {
                    case "main_menu" -> client.gui.setScreen(new MainMenuScreen());
                    case "world_menu" -> client.gui.setScreen(new WorldMenuScreen());
                    case "player_menu" -> client.gui.setScreen(new PlayerMenuScreen());
                    case "gamemode_menu" -> client.gui.setScreen(new GamemodeMenuScreen());
                    case "dash_settings_menu" -> client.gui.setScreen(new DashSettingsMenuScreen());
                    case "dash_look_menu" -> client.gui.setScreen(new DashLookMenuScreen());
                    default -> {}
                }
            });
        });
    }
}
