package com.abdo.crystal_miner;

import com.abdo.crystal_miner.client.gui.GiftControlGuiScreen;
import com.abdo.crystal_miner.client.gui.MiningBoostGuiScreen;
import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.lang.reflect.Method;

public class CrystalminerModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenGuiPayload.TYPE, (payload, context) -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> {
                Screen targetScreen = switch (payload.guiId()) {
                    case "gift_control_gui" -> new GiftControlGuiScreen();
                    case "mining_boost_gui" -> new MiningBoostGuiScreen();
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
            CrystalminerMod.LOGGER.warn("No compatible screen setter found for guiId={}", guiId);
        } catch (ReflectiveOperationException e) {
            CrystalminerMod.LOGGER.error("Failed to open GUI screen for guiId={}", guiId, e);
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
