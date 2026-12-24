package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArBroadcastGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 196;
    private static final int PANEL_HEIGHT = 176;

    public ArBroadcastGuiScreen() {
        super(Component.literal("مركز الرسائل والعناوين"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("أهلا بكم"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"أهلا بكم في السيرفر\",\"color\":\"gold\",\"bold\":true}"); } }).bounds(left + 16, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("بدء المسابقة"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"بدأت المسابقة الآن\",\"color\":\"green\",\"bold\":true}"); } }).bounds(left + 100, top + 30, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("استعدوا للحدث"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"استعدوا للحدث الكبير\",\"color\":\"aqua\",\"bold\":true}"); } }).bounds(left + 16, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إعادة تشغيل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"إعادة تشغيل قريبة\",\"color\":\"red\",\"bold\":true}"); } }).bounds(left + 100, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("حفظ العالم"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("title @a title {\"text\":\"جاري حفظ العالم\",\"color\":\"yellow\",\"bold\":true}"); } }).bounds(left + 16, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("صوت تنبيه"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("playsound minecraft:block.bell.use master @a"); } }).bounds(left + 100, top + 82, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("رجوع للإدارة"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new ArAdminHubScreen()); } }).bounds(left + 16, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE81F1406);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFFF59E0B);


        graphics.text(this.font, Component.literal("رسائل تظهر بشاشة الجميع"), left + 16, top + 14, 0xFFFDE68A, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
