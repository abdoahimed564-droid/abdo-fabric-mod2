package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArServerGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public ArServerGuiScreen() {
        super(Component.literal("إعدادات السيرفر والطقس"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("نهار صافي"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set day"); } }).bounds(left + 16, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("منتصف الليل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set midnight"); } }).bounds(left + 100, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("طقس مشمس"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("weather clear"); } }).bounds(left + 16, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("طقس ممطر"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("weather rain"); } }).bounds(left + 100, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سرعة للجميع"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @a minecraft:speed 120 1"); } }).bounds(left + 16, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("رؤية ليلية"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @a minecraft:night_vision 300 0"); } }).bounds(left + 100, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("رجوع للإدارة"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArAdminHubScreen()); } }).bounds(left + 16, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE806202E);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF0EA5E9);


        graphics.text(this.font, Component.literal("تحكم سريع بالوقت والطقس"), left + 16, top + 14, 0xFFBAE6FD, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
