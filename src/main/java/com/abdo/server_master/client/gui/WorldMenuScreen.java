package com.abdo.server_master.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WorldMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public WorldMenuScreen() {
        super(Component.literal("التحكم في العالم والطقس"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("صباح"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set day"); } }).bounds(left + 14, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("ظهر"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set noon"); } }).bounds(left + 100, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("غروب"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set sunset"); } }).bounds(left + 14, top + 62, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("منتصف الليل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set midnight"); } }).bounds(left + 100, top + 62, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("جو صافي"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("weather clear"); } }).bounds(left + 14, top + 86, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("مطر"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("weather rain"); } }).bounds(left + 100, top + 86, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("عاصفة رعدية"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("weather thunder"); } }).bounds(left + 14, top + 110, 112, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("إعدادات الوقت والطقس وقواعد العالم"), left + 12, top + 18, 0xFF7DD3FC, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
