package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WorldPanelScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public WorldPanelScreen() {
        super(Component.literal("World & Gamemode Control"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Set Day & Clear Sky"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("clear_day_preset")); }).bounds(left + 26, top + 34, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Mode: Creative"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode creative @p"); } }).bounds(left + 26, top + 56, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Mode: Survival"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode survival @p"); } }).bounds(left + 26, top + 78, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Back to Admin Hub"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new EmeraldPanelScreen()); } }).bounds(left + 26, top + 100, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close Panel"), button -> { this.onClose(); }).bounds(left + 26, top + 120, 144, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("World & Server Controls"), left + 26, top + 20, 0xFFE2E8F0, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
