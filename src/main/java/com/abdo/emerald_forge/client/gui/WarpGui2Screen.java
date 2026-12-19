package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WarpGui2Screen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public WarpGui2Screen() {
        super(Component.literal("Fast Teleport"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Spawn Point"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("tp @p 0 100 0"); } }).bounds(left + 24, top + 36, 128, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Night Vision"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:night_vision 60 0"); } }).bounds(left + 24, top + 66, 128, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Speed Boost"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:speed 30 2"); } }).bounds(left + 24, top + 96, 128, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> { this.onClose(); }).bounds(left + 44, top + 132, 88, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF14B8A6);


        graphics.text(this.font, Component.literal("Warp Destinations"), left + 16, top + 12, 0xFF38BDF8, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
