package com.abdo.crystal_miner.client.gui;

import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CrystalMinerGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public CrystalMinerGuiScreen() {
        super(Component.literal("Crystal Miner Kit"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Haste II (2m)"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:haste 120 1"); } }).bounds(left + 16, top + 34, 144, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Night Vision"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:night_vision 180 0"); } }).bounds(left + 16, top + 61, 144, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Water Breathing"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:water_breathing 120 0"); } }).bounds(left + 16, top + 88, 144, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Activate"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("crystal_miner_pulse")); }).bounds(left + 16, top + 120, 70, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> { this.onClose(); }).bounds(left + 90, top + 120, 70, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8102542);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("Crystal Miner Kit"), left + 16, top + 12, 0xFF818CF8, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
