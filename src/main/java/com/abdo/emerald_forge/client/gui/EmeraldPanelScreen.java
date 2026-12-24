package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class EmeraldPanelScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public EmeraldPanelScreen() {
        super(Component.literal("Emerald Forge Admin Hub"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("World & Gamemode Panel"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new WorldPanelScreen()); } }).bounds(left + 26, top + 34, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Activate Admin Buffs"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("guardian_boost")); }).bounds(left + 26, top + 56, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Give Admin Supplies"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @p minecraft:golden_apple 16"); } }).bounds(left + 26, top + 78, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Save World & Notify"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("save_world_alert")); }).bounds(left + 26, top + 100, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close Panel"), button -> { this.onClose(); }).bounds(left + 26, top + 120, 144, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("Emerald Forge Admin Hub"), left + 26, top + 20, 0xFFE2E8F0, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
