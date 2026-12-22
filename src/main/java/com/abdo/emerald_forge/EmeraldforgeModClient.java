package com.abdo.emerald_forge;

import com.abdo.emerald_forge.client.gui.AdminGui1Screen;
import com.abdo.emerald_forge.client.gui.AdminPanelScreen;
import com.abdo.emerald_forge.client.gui.ShopGui3Screen;
import com.abdo.emerald_forge.client.gui.WarpGui2Screen;
import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.lang.reflect.Method;

public class EmeraldforgeModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> {
                Screen targetScreen = switch (payload.guiId()) {
                    case "admin_gui_1" -> new AdminGui1Screen();
                    case "warp_gui_2" -> new WarpGui2Screen();
                    case "shop_gui_3" -> new ShopGui3Screen();
                    case "admin_panel" -> new AdminPanelScreen();
                    default -> null;
                };
                if (targetScreen != null) {
                    openScreenSafely(client, targetScreen, payload.guiId());
                }
            });
        });
    }

    private static void openScreenSafely(Minecraft client, Screen screen, String guiId) {
        try {
            Method setScreenMethod = findSetScreenMethod(client.getClass());
            if (setScreenMethod != null) {
                setScreenMethod.invoke(client, screen);
                return;
            }
            EmeraldforgeMod.LOGGER.warn("No compatible screen setter found for guiId={}", guiId);
        } catch (ReflectiveOperationException e) {
            EmeraldforgeMod.LOGGER.error("Failed to open GUI screen for guiId={}", guiId, e);
        }
    }

    private static Method findSetScreenMethod(Class<?> type) {
        for (Method method : type.getMethods()) {
            if (method.getParameterCount() == 1
                    && Screen.class.isAssignableFrom(method.getParameterTypes()[0])
                    && (method.getName().contains("Screen") || method.getName().contains("screen"))) {
                return method;
            }
        }
        return null;
    }
}
