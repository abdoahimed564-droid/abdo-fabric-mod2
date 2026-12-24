package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArAdminHubScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public ArAdminHubScreen() {
        super(Component.literal("لوحة الإدارة الرئيسية"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("إذاعة السيرفر"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArBroadcastGuiScreen()); } }).bounds(left + 16, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تحكم السيرفر"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArServerGuiScreen()); } }).bounds(left + 100, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قائمة اللاعبين"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArPlayerHubScreen()); } }).bounds(left + 16, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("الانتقال السريع"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArAdminHubScreen()); } }).bounds(left + 100, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("شفاء الجميع"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @a minecraft:instant_health 1 2"); } }).bounds(left + 16, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تنبيه صيانة"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("server_alert_proc")); }).bounds(left + 100, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("ترحيب بالجميع"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("welcome_all_proc")); }).bounds(left + 16, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8052E23);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("اختر قسم الإدارة والتحكم"), left + 16, top + 14, 0xFF6EE7B7, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
