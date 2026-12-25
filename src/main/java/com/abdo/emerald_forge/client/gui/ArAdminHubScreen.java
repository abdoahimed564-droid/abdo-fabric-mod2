package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArAdminHubScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public ArAdminHubScreen() {
        super(Component.literal("لوحة الإدارة الرئيسية"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("إذاعة السيرفر"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArBroadcastGuiScreen()); } }).bounds(left + 4, top + 28, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تحكم السيرفر"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArServerGuiScreen()); } }).bounds(left + 92, top + 28, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قائمة اللاعبين"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArPlayerHubScreen()); } }).bounds(left + 4, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("الانتقال السريع"), button -> { this.onClose(); }).bounds(left + 92, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("شفاء الجميع"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @a minecraft:instant_health 1 2"); } }).bounds(left + 4, top + 80, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تنبيه صيانة"), button -> { this.onClose(); }).bounds(left + 92, top + 80, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("ترحيب بالجميع"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"أهلاً بالجميع!\",\"color\":\"gold\",\"bold\":true}"); } }).bounds(left + 4, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF14B8A6);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
