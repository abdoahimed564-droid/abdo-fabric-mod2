package com.abdo.bot_commander.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class StructuresHubArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 182;

    public StructuresHubArScreen() {
        super(Component.literal("مركز المنشآت السريعة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("برج مراقبة أمامي"), button -> { this.onClose(); }).bounds(left + 14, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("برجان وجسر أمامي"), button -> { this.onClose(); }).bounds(left + 100, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("سور محصن أمامي"), button -> { this.onClose(); }).bounds(left + 14, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("منارة ساحلية"), button -> { this.onClose(); }).bounds(left + 100, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("غرفة تطوير كاملة"), button -> { this.onClose(); }).bounds(left + 14, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("مهبط طائرات"), button -> { this.onClose(); }).bounds(left + 100, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("البناءات العملاقة"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new MegaBuildsGuiArScreen()); } }).bounds(left + 14, top + 124, 112, 24).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80C1425);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("ابراج ومنشآت كاملة تظهر أمامك فوراً"), left + 12, top + 10, 0xFF6EE7B7, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
