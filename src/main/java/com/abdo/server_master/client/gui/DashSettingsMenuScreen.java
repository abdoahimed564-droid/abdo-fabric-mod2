package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DashSettingsMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public DashSettingsMenuScreen() {
        super(Component.literal("إعدادات أداة الدفعة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("خفيفة (4)"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_set_4")); }).bounds(left + 12, top + 54, 104, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("متوسطة (8)"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_set_8")); }).bounds(left + 108, top + 54, 104, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قوية (14)"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_set_14")); }).bounds(left + 12, top + 78, 104, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("خارقة (22)"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_set_22")); }).bounds(left + 108, top + 78, 104, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("هبوط بطيء: تشغيل"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_safe_on")); }).bounds(left + 12, top + 118, 104, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("اضبط قوة الدفعة والحماية والمؤثرات"), left + 10, top + 24, 0xFFBAE6FD, false);
        graphics.text(this.font, Component.literal("قوة الدفعة (المسافة):"), left + 10, top + 40, 0xFF38BDF8, false);
        graphics.text(this.font, Component.literal("الحماية والمؤثرات البصرية:"), left + 10, top + 104, 0xFF38BDF8, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
