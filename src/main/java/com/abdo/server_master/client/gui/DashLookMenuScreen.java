package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DashLookMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public DashLookMenuScreen() {
        super(Component.literal("إعدادات الدفعة الثلاثية"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("انطلاق الآن في اتجاه النظر"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_look_dash_3d")); }).bounds(left + 26, top + 38, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قوة 6"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_look_dist_6")); }).bounds(left + 16, top + 62, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قوة 12"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_look_dist_12")); }).bounds(left + 100, top + 62, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قوة 20"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_look_dist_20")); }).bounds(left + 16, top + 86, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("حماية سقوط"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_look_safe_mode")); }).bounds(left + 100, top + 86, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق"), button -> { this.onClose(); }).bounds(left + 58, top + 112, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80C4A6E);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("اختر قوة الدفعة في اتجاه نظرك"), left + 16, top + 20, 0xFFE0F2FE, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
