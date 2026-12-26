package com.abdo.bot_commander.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SquadOpsGuiArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 186;

    public SquadOpsGuiArScreen() {
        super(Component.literal("عمليات الفرقة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("تقوية هجومية"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @s minecraft:strength 60 1"); } }).bounds(left + 14, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("علاج فوري"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @s minecraft:regeneration 15 2"); } }).bounds(left + 110, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("استدعاء الفرقة"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("botsquad"); } }).bounds(left + 14, top + 78, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("حقيبة القائد"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("botkit"); } }).bounds(left + 110, top + 78, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("رجوع للرئيسية"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new BotHubGuiArScreen()); } }).bounds(left + 14, top + 120, 102, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق"), button -> { this.onClose(); }).bounds(left + 110, top + 120, 102, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8042F2E);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("أوامر دعم الفرقة"), left + 12, top + 10, 0xFF34D399, false);
        graphics.text(this.font, Component.literal("تحكم سريع في القوة والإمداد"), left + 12, top + 26, 0xFFE2E8F0, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
