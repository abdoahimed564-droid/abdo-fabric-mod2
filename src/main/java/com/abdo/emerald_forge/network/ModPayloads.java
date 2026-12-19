package com.abdo.emerald_forge.network;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public class ModPayloads {
    public record OpenGuiPayload(String guiId, int initialTab) implements CustomPacketPayload {
        public static final Type<OpenGuiPayload> TYPE =
                new Type<>(Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "open_gui"));
        public static final StreamCodec<RegistryFriendlyByteBuf, OpenGuiPayload> CODEC =
                StreamCodec.composite(
                        ByteBufCodecs.STRING_UTF8, OpenGuiPayload::guiId,
                        ByteBufCodecs.INT, OpenGuiPayload::initialTab,
                        OpenGuiPayload::new
                );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record RunActionPayload(String actionId, String payloadData) implements CustomPacketPayload {
        public static final Type<RunActionPayload> TYPE =
                new Type<>(Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "run_action"));
        public static final StreamCodec<RegistryFriendlyByteBuf, RunActionPayload> CODEC =
                StreamCodec.composite(
                        ByteBufCodecs.STRING_UTF8, RunActionPayload::actionId,
                        ByteBufCodecs.STRING_UTF8, RunActionPayload::payloadData,
                        RunActionPayload::new
                );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public static void registerPayloads() {
        PayloadTypeRegistry.clientboundPlay().register(OpenGuiPayload.TYPE, OpenGuiPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(RunActionPayload.TYPE, RunActionPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(RunActionPayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() ->
                    ModProcedures.executeAction(payload.actionId(), payload.payloadData(), player.level(), player)
            );
        });
    }

    public static void sendOpenGui(ServerPlayer player, String guiId, int initialTab) {
        ServerPlayNetworking.send(player, new OpenGuiPayload(guiId, initialTab));
    }
}
