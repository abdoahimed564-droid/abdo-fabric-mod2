package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArServerGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public ArServerGuiScreen() {
        super(Component.literal("إعدادات السيرفر والطقس"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("نهار صافي"), button -> { this.onClose(); }).bounds(left + 8, top + 28, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("منتصف الليل"), button -> { this.onClose(); }).bounds(left + 92, top + 28, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("طقس مشمس"), button -> { this.onClose(); }).bounds(left + 8, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("طقس ممطر"), button -> { this.onClose(); }).bounds(left + 96, top + 56, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سرعة للجميع"), button -> { this.onClose(); }).bounds(left + 12, top + 84, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("رؤية ليلية"), button -> { this.onClose(); }).bounds(left + 96, top + 84, 80, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("رجوع للإدارة"), button -> { this.onClose(); }).bounds(left + 12, top + 108, 80, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF14B8A6);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
