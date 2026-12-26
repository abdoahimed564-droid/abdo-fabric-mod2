package com.abdo.bot_commander.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArmyOpsGuiArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 195;

    public ArmyOpsGuiArScreen() {
        super(Component.literal("قيادة جيش البوتات الحقيقية"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("فرقة جولم حديد"), button -> { this.onClose(); }).bounds(left + 14, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("سرب درونات"), button -> { this.onClose(); }).bounds(left + 100, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("قاعدة جيش أمامية"), button -> { this.onClose(); }).bounds(left + 14, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("كلاب حراسة"), button -> { this.onClose(); }).bounds(left + 100, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("علاج وإصلاح"), button -> { this.onClose(); }).bounds(left + 14, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("مسح راداري"), button -> { this.onClose(); }).bounds(left + 100, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("إنزال إمدادات"), button -> { this.onClose(); }).bounds(left + 14, top + 120, 112, 24).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8111827);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFFF43F5E);


        graphics.text(this.font, Component.literal("استدعاء وحدات حقيقية وإمدادات فورية"), left + 12, top + 10, 0xFFFDA4AF, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
