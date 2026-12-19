package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.HubGuiScreen;
import com.abdo.emerald_forge.client.gui.MenuGui2Screen;
import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class EmeraldforgeModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> {
                Object screen = switch (payload.guiId()) {
                    case "hub_gui" -> new HubGuiScreen();
                    case "menu_gui_2" -> new MenuGui2Screen();
                    default -> null;
                };
                if (screen != null) {
                    EmeraldforgeMod.LOGGER.info("Requested GUI screen: {}", payload.guiId());
                }
            });
        });
    }
}
