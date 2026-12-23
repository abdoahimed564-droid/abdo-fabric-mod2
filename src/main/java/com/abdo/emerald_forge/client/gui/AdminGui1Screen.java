package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AdminGui1Screen extends Screen {
    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 270;

    public AdminGui1Screen() {
        super(Component.literal("لوحة تحكم إميرالد فورج"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("إدارة السيرفر"), button -> { this.onClose(); }).bounds(left + 16, top + 48, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("إدارة اللاعبين"), button -> { this.onClose(); }).bounds(left + 181, top + 48, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("التحكم بالعالم"), button -> { this.onClose(); }).bounds(left + 16, top + 84, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("أوضاع اللعب"), button -> { this.onClose(); }).bounds(left + 181, top + 84, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("إدارة المخزون"), button -> { this.onClose(); }).bounds(left + 16, top + 120, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("إدارة الانتقال"), button -> { this.onClose(); }).bounds(left + 181, top + 120, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("التأثيرات والقدرات"), button -> { this.onClose(); }).bounds(left + 16, top + 156, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("أدوات الأدمن"), button -> { this.onClose(); }).bounds(left + 180, top + 156, 155, 29).build());
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق القائمة"), button -> { this.onClose(); }).bounds(left + 132, top + 215, 96, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF00F5D4);




        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
