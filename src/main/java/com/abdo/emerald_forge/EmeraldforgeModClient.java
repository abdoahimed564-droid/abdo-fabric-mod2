package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.HubGuiScreen;
import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class EmeraldforgeModClient implements ClientModInitializer {
    public static KeyMapping OPEN_HUB_KEY;

    @Override
    public void onInitializeClient() {
        OPEN_HUB_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.emerald_forge.open_hub",
                GLFW.GLFW_KEY_G,
                KeyMapping.Category.MISC
        ));

        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            context.client().execute(() -> {
                var client = context.client();
                if ("hub_gui".equals(payload.guiId())) {
                    client.gui.setScreen(new HubGuiScreen(payload.initialTab()));
                }
            });
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_HUB_KEY.consumeClick()) {
                if (client.player != null && client.screen == null) {
                    ClientPlayNetworking.send(new ModPayloads.RunActionPayload("open_hub_request", ""));
                }
            }
        });
    }
}
