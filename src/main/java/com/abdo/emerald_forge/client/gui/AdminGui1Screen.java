package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AdminGui1Screen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public AdminGui1Screen() {
        super(Component.literal("Admin Control Panel"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Day"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set day"); } }).bounds(left + 16, top + 32, 68, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Night"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("time set night"); } }).bounds(left + 92, top + 32, 68, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Creative"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode creative @p"); } }).bounds(left + 16, top + 58, 68, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Survival"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamemode survival @p"); } }).bounds(left + 93, top + 59, 68, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Heal & Clear Weather"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @p minecraft:instant_health 1 2"); } }).bounds(left + 16, top + 84, 144, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سرعة"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new WarpGui2Screen()); } }).bounds(left + 16, top + 114, 52, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("كيب انتفتوري تفعيل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamerule keepInventory true"); } }).bounds(left + 71, top + 114, 92, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("كيب انتفتوري تفعيل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("gamerule keepInventory false"); } }).bounds(left + 72, top + 140, 90, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF14B8A6);


        graphics.text(this.font, Component.literal("Admin Controls"), left + 16, top + 8, 0xFF00F5D4, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
