package com.abdo.emerald_forge.network;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public class ModPayloads {
    public record OpenGuiPayload(String guiId) implements CustomPacketPayload {
        public static final Type<OpenGuiPayload> TYPE =
                new Type<>(Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "open_gui"));
        public static final StreamCodec<RegistryFriendlyByteBuf, OpenGuiPayload> CODEC =
                StreamCodec.composite(ByteBufCodecs.STRING_UTF8, OpenGuiPayload::guiId, OpenGuiPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record RunProcedurePayload(String procedureId) implements CustomPacketPayload {
        public static final Type<RunProcedurePayload> TYPE =
                new Type<>(Identifier.fromNamespaceAndPath(EmeraldforgeMod.MOD_ID, "run_procedure"));
        public static final StreamCodec<RegistryFriendlyByteBuf, RunProcedurePayload> CODEC =
                StreamCodec.composite(ByteBufCodecs.STRING_UTF8, RunProcedurePayload::procedureId, RunProcedurePayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public static void registerPayloads() {
        PayloadTypeRegistry.clientboundPlay().register(OpenGuiPayload.TYPE, OpenGuiPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(RunProcedurePayload.TYPE, RunProcedurePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(RunProcedurePayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> ModProcedures.executeById(payload.procedureId(), player.level(), player));
        });
    }

    public static void sendOpenGui(ServerPlayer player, String guiId) {
        ServerPlayNetworking.send(player, new OpenGuiPayload(guiId));
    }

    public static void sendRunProcedure(String procedureId) {
        ClientPlayNetworking.send(new RunProcedurePayload(procedureId));
    }
}
