package com.abdo.crystal_miner.client.gui;

import com.abdo.crystal_miner.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class GiftControlGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public GiftControlGuiScreen() {
        super(Component.literal("Gift Control Panel"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Gift 8x Crystal Shards"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @a crystal_miner:crystal_shard 8"); } }).bounds(left + 18, top + 26, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Gift Crystal Pickaxe"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @a crystal_miner:crystal_pickaxe 1"); } }).bounds(left + 18, top + 50, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Gift 4x Miner Apples"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @a crystal_miner:crystal_apple 4"); } }).bounds(left + 18, top + 74, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Send Party Gift Drop"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("distribute_crystal_gift")); }).bounds(left + 18, top + 98, 140, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> { this.onClose(); }).bounds(left + 48, top + 120, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80C4A6E);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF22D3EE);


        graphics.text(this.font, Component.literal("Distribute Player Gifts"), left + 18, top + 10, 0xFFA5F3FC, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
