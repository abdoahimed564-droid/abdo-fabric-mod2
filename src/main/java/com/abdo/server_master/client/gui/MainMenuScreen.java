package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MainMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public MainMenuScreen() {
        super(Component.literal("لوحة التحكم الرئيسية"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("العالم والطقس"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new WorldMenuScreen()); } }).bounds(left + 12, top + 28, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إدارة اللاعبين"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new PlayerMenuScreen()); } }).bounds(left + 132, top + 28, 82, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("أطوار اللعب"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new GamemodeMenuScreen()); } }).bounds(left + 12, top + 52, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("القوى والتأثيرات"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new MainMenuScreen()); } }).bounds(left + 132, top + 52, 76, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إدارة السيرفر"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new MainMenuScreen()); } }).bounds(left + 12, top + 76, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("البناء السريع"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new MainMenuScreen()); } }).bounds(left + 132, top + 76, 83, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("شفاء كامل فوري"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_full_heal")); }).bounds(left + 12, top + 100, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("ايرون للكل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("give @a minecraft:iron_ingot 10"); } }).bounds(left + 132, top + 100, 81, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);

        // Texture widget: server_master:textures/gui/item_tex_16.png
        graphics.fill(left + 48, top + 128, left + 177, top + 191, 0x550F172A);
        graphics.outline(left + 48, top + 128, 129, 63, 0xFF10B981);
        graphics.text(this.font, Component.literal("اختر قسم التحكم في السيرفر"), left + 12, top + 8, 0xFF6EE7B7, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
