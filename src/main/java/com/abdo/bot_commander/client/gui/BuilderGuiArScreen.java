package com.abdo.bot_commander.client.gui;

import com.abdo.bot_commander.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class BuilderGuiArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 186;

    public BuilderGuiArScreen() {
        super(Component.literal("قائمة بناء الأبراج"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("برج مراقبة"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_watchtower_proc")); }).bounds(left + 14, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("برجين توأم"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_twin_towers_proc")); }).bounds(left + 110, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("سور دفاعي"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_wall_proc")); }).bounds(left + 14, top + 78, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("منارة طاقة"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_beacon_proc")); }).bounds(left + 110, top + 78, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("رجوع للرئيسية"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new BotHubGuiArScreen()); } }).bounds(left + 14, top + 120, 102, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق"), button -> { this.onClose(); }).bounds(left + 110, top + 120, 102, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE81E1B4B);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFFF59E0B);


        graphics.text(this.font, Component.literal("مهندس الأبراج التلقائي"), left + 12, top + 10, 0xFFFBBF24, false);
        graphics.text(this.font, Component.literal("اختر المنشأة المطلوب بناؤها"), left + 12, top + 26, 0xFFE2E8F0, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
