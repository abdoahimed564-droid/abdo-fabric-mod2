package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.AdminGui1Screen;
import com.abdo.emerald_forge.client.gui.AdminPanelScreen;
import com.abdo.emerald_forge.client.gui.WarpGui2Screen;
import com.abdo.emerald_forge.client.gui.ShopGui3Screen;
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
                    case "admin_gui_1" -> client.gui.setScreen(new AdminGui1Screen());
                    case "warp_gui_2" -> client.gui.setScreen(new WarpGui2Screen());
                    case "shop_gui_3" -> client.gui.setScreen(new ShopGui3Screen());
                    case "admin_panel" -> client.gui.setScreen(new AdminPanelScreen());
                    default -> {}
                }
            });
        });
    }
}
