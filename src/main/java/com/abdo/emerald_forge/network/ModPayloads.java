package com.abdo.emerald_forge.network;

import com.abdo.emerald_forge.EmeraldforgeMod;
import com.abdo.emerald_forge.registry.ModProcedures;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class ModPayloads {
    public record OpenGuiPayload(String guiId) implements CustomPayload {
        public static final Id<OpenGuiPayload> ID = new Id<>(Identifier.of(EmeraldforgeMod.MOD_ID, "open_gui"));
        public static final PacketCodec<RegistryByteBuf, OpenGuiPayload> CODEC =
                PacketCodec.tuple(PacketCodecs.STRING, OpenGuiPayload::guiId, OpenGuiPayload::new);

        @Override
        public Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record RunProcedurePayload(String procedureId) implements CustomPayload {
        public static final Id<RunProcedurePayload> ID = new Id<>(Identifier.of(EmeraldforgeMod.MOD_ID, "run_procedure"));
        public static final PacketCodec<RegistryByteBuf, RunProcedurePayload> CODEC =
                PacketCodec.tuple(PacketCodecs.STRING, RunProcedurePayload::procedureId, RunProcedurePayload::new);

        @Override
        public Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public static void registerPayloads() {
        PayloadTypeRegistry.playS2C().register(OpenGuiPayload.ID, OpenGuiPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RunProcedurePayload.ID, RunProcedurePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(RunProcedurePayload.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            context.server().execute(() -> ModProcedures.executeById(payload.procedureId(), player.getWorld(), player));
        });
    }

    public static void sendOpenGui(ServerPlayerEntity player, String guiId) {
        ServerPlayNetworking.send(player, new OpenGuiPayload(guiId));
    }
}
