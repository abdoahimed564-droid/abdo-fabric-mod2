package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArPlayerHubScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public ArPlayerHubScreen() {
        super(Component.literal("قائمة خدمات اللاعب"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("شفاء فوري"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:regeneration 15 1"); } }).bounds(left + 16, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إشباع الطعام"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:saturation 5 2"); } }).bounds(left + 100, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تعزيز السرعة"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:speed 60 1"); } }).bounds(left + 16, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("قفزة عالية"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:jump_boost 60 1"); } }).bounds(left + 100, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("الانتقال السريع"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArAdminHubScreen()); } }).bounds(left + 16, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("هدية يومية"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("daily_gift_proc")); }).bounds(left + 100, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("حماية مؤقتة"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:resistance 60 0"); } }).bounds(left + 16, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8072B20);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF34D399);


        graphics.text(this.font, Component.literal("أدوات ومساعدات اللاعب"), left + 16, top + 14, 0xFFA7F3D0, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
