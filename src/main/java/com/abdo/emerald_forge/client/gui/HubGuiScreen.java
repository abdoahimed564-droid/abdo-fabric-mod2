package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HubGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 276;
    private static final int PANEL_HEIGHT = 204;

    private int activeTab;
    private EditBox targetInput;
    private EditBox coordsInput;

    public HubGuiScreen() {
        this(0);
    }

    public HubGuiScreen(int initialTab) {
        super(Component.translatable("gui.emerald_forge.hub_gui.title"));
        this.activeTab = Math.max(0, Math.min(3, initialTab));
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets();

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // تبويبات التنقل العلوية
        String[] tabKeys = {
                "gui.emerald_forge.tab.control",
                "gui.emerald_forge.tab.warp",
                "gui.emerald_forge.tab.world",
                "gui.emerald_forge.tab.kits"
        };
        int tabW = 60;
        for (int i = 0; i < 4; i++) {
            final int tabIndex = i;
            Button tabBtn = Button.builder(Component.translatable(tabKeys[i]), btn -> {
                this.activeTab = tabIndex;
                this.init();
            }).bounds(left + 12 + i * (tabW + 4), top + 28, tabW, 20).build();
            tabBtn.active = (this.activeTab != i);
            this.addRenderableWidget(tabBtn);
        }

        int contentTop = top + 58;

        if (activeTab == 0) {
            targetInput = new EditBox(this.font, left + 14, contentTop, PANEL_WIDTH - 28, 20, Component.translatable("gui.emerald_forge.target_hint"));
            targetInput.setHint(Component.translatable("gui.emerald_forge.target_hint"));
            this.addRenderableWidget(targetInput);

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.heal_feed"), btn ->
                    send("heal_feed", targetInput.getValue())).bounds(left + 14, contentTop + 28, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.toggle_fly"), btn ->
                    send("toggle_fly", targetInput.getValue())).bounds(left + 142, contentTop + 28, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.super_buff"), btn ->
                    send("super_buff", targetInput.getValue())).bounds(left + 14, contentTop + 56, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.wand_pulse"), btn ->
                    send("wand_pulse", "")).bounds(left + 142, contentTop + 56, 120, 22).build());
        } else if (activeTab == 1) {
            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.tp_spawn"), btn ->
                    send("tp_spawn", "")).bounds(left + 14, contentTop, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.tp_home"), btn ->
                    send("tp_home", "")).bounds(left + 142, contentTop, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.set_home"), btn ->
                    send("set_home", "")).bounds(left + 14, contentTop + 28, PANEL_WIDTH - 28, 22).build());

            coordsInput = new EditBox(this.font, left + 14, contentTop + 56, 176, 20, Component.literal("0, 100, 0"));
            coordsInput.setHint(Component.literal("X, Y, Z"));
            this.addRenderableWidget(coordsInput);

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.go"), btn ->
                    send("tp_coords", coordsInput.getValue())).bounds(left + 196, contentTop + 55, 66, 22).build());
        } else if (activeTab == 2) {
            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.time_day"), btn ->
                    send("time_day", "")).bounds(left + 14, contentTop, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.time_night"), btn ->
                    send("time_night", "")).bounds(left + 142, contentTop, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.weather_clear"), btn ->
                    send("weather_clear", "")).bounds(left + 14, contentTop + 28, 120, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.weather_storm"), btn ->
                    send("weather_storm", "")).bounds(left + 142, contentTop + 28, 120, 22).build());
        } else {
            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.kit_admin"), btn ->
                    send("give_kit_admin", "")).bounds(left + 14, contentTop, PANEL_WIDTH - 28, 24).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.kit_emerald"), btn ->
                    send("give_kit_emerald", "")).bounds(left + 14, contentTop + 32, PANEL_WIDTH - 28, 24).build());
        }

        this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.close"), btn -> this.onClose())
                .bounds(left + PANEL_WIDTH - 86, top + PANEL_HEIGHT - 32, 72, 22).build());
    }

    private void send(String actionId, String data) {
        ClientPlayNetworking.send(new ModPayloads.RunActionPayload(actionId, data == null ? "" : data));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // خلفية نيون داكنة مع إطار زمردي/سيان
        graphics.fill(left - 2, top - 2, left + PANEL_WIDTH + 2, top + PANEL_HEIGHT + 2, 0x8000F5D4);
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xF00B1120);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);

        // شريط علوي
        graphics.fill(left, top, left + PANEL_WIDTH, top + 24, 0xFF0F172A);
        graphics.text(this.font, Component.translatable("gui.emerald_forge.hub_gui.title"), left + 14, top + 8, 0xFF34D399, false);

        // شارة الحالة السفلية
        graphics.text(this.font, Component.translatable("gui.emerald_forge.footer_hint"), left + 14, top + PANEL_HEIGHT - 26, 0xFF94A3B8, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
