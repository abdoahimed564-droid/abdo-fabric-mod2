package com.abdo.bot_commander.client.gui;

import com.abdo.bot_commander.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MegaBuildsGuiArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public MegaBuildsGuiArScreen() {
        super(Component.literal("مهندس البناءات العملاقة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("قلعة كاملة"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_castle_proc")); }).bounds(left + 14, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("مخبأ دفاعي"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_bunker_proc")); }).bounds(left + 100, top + 30, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("منزل حديث"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_modern_house_proc")); }).bounds(left + 14, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("جسر طويل"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_sky_bridge_proc")); }).bounds(left + 100, top + 60, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("حلبة قتال"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_arena_proc")); }).bounds(left + 14, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("مزرعة جاهزة"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("build_farm_proc")); }).bounds(left + 100, top + 90, 112, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("مستودع أسلحة"), button -> { this.onClose(); }).bounds(left + 14, top + 120, 112, 24).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("جميع البناءات تترسبن أمامك مباشرة"), left + 12, top + 10, 0xFF38BDF8, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
