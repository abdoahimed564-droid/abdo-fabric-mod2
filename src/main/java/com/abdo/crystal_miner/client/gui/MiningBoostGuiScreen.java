package com.abdo.crystal_miner.client.gui;

import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MiningBoostGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public MiningBoostGuiScreen() {
        super(Component.literal("Crystal Mine Hub"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Activate Haste III"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("mining_haste_boost")); }).bounds(left + 18, top + 26, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Break 10x10 Quarry"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("crystal_quarry_break")); }).bounds(left + 18, top + 50, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Claim Crystal Pickaxe"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @p crystal_miner:crystal_pickaxe 1"); } }).bounds(left + 18, top + 74, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Open Gift Control Menu"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new GiftControlGuiScreen()); } }).bounds(left + 18, top + 98, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> { this.onClose(); }).bounds(left + 48, top + 120, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8082F49);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("Fast Mining Controls"), left + 18, top + 10, 0xFFBAE6FD, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
