package com.abdo.server_master.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class GamemodeMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public GamemodeMenuScreen() {
        super(Component.literal("أطوار اللعب والصعوبة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("سرفايفل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode survival @s"); } }).bounds(left + 14, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("كرييتف"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode creative @s"); } }).bounds(left + 100, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("مغامرة"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode adventure @s"); } }).bounds(left + 14, top + 64, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("مشاهد"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode spectator @s"); } }).bounds(left + 100, top + 64, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سلمي"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("difficulty peaceful"); } }).bounds(left + 14, top + 90, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سهل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("difficulty easy"); } }).bounds(left + 100, top + 90, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("عادي"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("difficulty normal"); } }).bounds(left + 14, top + 116, 112, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF0EA5E9);


        graphics.text(this.font, Component.literal("تبديل طور اللعب ومستوى الصعوبة"), left + 12, top + 18, 0xFF7DD3FC, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
