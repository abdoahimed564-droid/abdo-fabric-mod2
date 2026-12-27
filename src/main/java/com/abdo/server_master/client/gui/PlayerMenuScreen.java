package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class PlayerMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 320;
    private static final int PANEL_HEIGHT = 285;

    private EditBox targetPlayerBox;
    private String statusMessage = "";
    private int statusColor = 0xFF6EE7B7;

    public PlayerMenuScreen() {
        super(Component.literal("أدوات وإدارة اللاعبين"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // حقل اسم اللاعب + زر @s
        this.targetPlayerBox = new EditBox(this.font, left + 14, top + 36, 226, 20, Component.literal("اسم اللاعب"));
        this.targetPlayerBox.setMaxLength(16);
        this.targetPlayerBox.setHint(Component.literal("اسم اللاعب (أو @s)"));
        this.addRenderableWidget(this.targetPlayerBox);

        this.addRenderableWidget(Button.builder(Component.literal("@s"), button -> onSelfSelect())
                .bounds(left + 246, top + 36, 60, 20).build());

        // الصف 1
        this.addRenderableWidget(Button.builder(Component.literal("شفاء كامل"), button -> onFullHeal())
                .bounds(left + 14, top + 64, 142, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("شفاء الجميع"), button -> onHealAll())
                .bounds(left + 164, top + 64, 142, 20).build());

        // الصف 2
        this.addRenderableWidget(Button.builder(Component.literal("إشباع كامل"), button -> onFullFeed())
                .bounds(left + 14, top + 90, 142, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("مسح التأثيرات"), button -> onClearEffects())
                .bounds(left + 164, top + 90, 142, 20).build());

        // الصف 3
        this.addRenderableWidget(Button.builder(Component.literal("سحب اللاعب إلي"), button -> onSummonTarget())
                .bounds(left + 14, top + 116, 142, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("جمع الكل إلي"), button -> onSummonAll())
                .bounds(left + 164, top + 116, 142, 20).build());

        // الصف 4
        this.addRenderableWidget(Button.builder(Component.literal("سباون للمحدد"), button -> onSetSpawn())
                .bounds(left + 14, top + 142, 142, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تنظيف الوحوش"), button -> onClearMobs())
                .bounds(left + 164, top + 142, 142, 20).build());

        // الصف 5: 10 آيرون جاهز
        this.addRenderableWidget(Button.builder(Component.literal("إعطاء 10 آيرون"), button -> onGiveIron())
                .bounds(left + 14, top + 170, 292, 20).build());

        // الصف 6: إغلاق
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق"), button -> this.onClose())
                .bounds(left + 14, top + 198, 292, 20).build());
    }

    private void onSelfSelect() {
        if (this.targetPlayerBox != null) {
            this.targetPlayerBox.setValue("@s");
        }
        setStatus("تم تحديد نفسك (@s)", 0xFF34D399);
    }

    private void onFullHeal() {
        String target = resolveTarget();
        ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_full_heal"));
        sendCommand("effect give " + target + " minecraft:instant_health 1 255 true");
        setStatus("شفاء كامل -> " + target, 0xFF34D399);
    }

    private void onHealAll() {
        ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_heal_all"));
        sendCommand("effect give @a minecraft:instant_health 1 255 true");
        setStatus("شفاء الجميع (@a)", 0xFF34D399);
    }

    private void onFullFeed() {
        String target = resolveTarget();
        sendCommand("effect give " + target + " minecraft:saturation 5 10 true");
        setStatus("إشباع كامل -> " + target, 0xFF34D399);
    }

    private void onClearEffects() {
        String target = resolveTarget();
        sendCommand("effect clear " + target);
        setStatus("مسح التأثيرات -> " + target, 0xFFFBBF24);
    }

    private void onSummonTarget() {
        String target = resolveTarget();
        sendCommand("tp " + target + " @s");
        setStatus("تم سحب " + target, 0xFF38BDF8);
    }

    private void onSummonAll() {
        sendCommand("tp @a @s");
        setStatus("تم جمع الجميع (@a)", 0xFF38BDF8);
    }

    private void onSetSpawn() {
        String target = resolveTarget();
        sendCommand("spawnpoint " + target + " ~ ~ ~");
        setStatus("تحديد سباون -> " + target, 0xFFA78BFA);
    }

    private void onClearMobs() {
        sendCommand("kill @e[type=!player,type=!item,type=!armor_stand]");
        setStatus("تم تنظيف الوحوش", 0xFFF87171);
    }

    private void onGiveIron() {
        String target = resolveTarget();
        sendCommand("give " + target + " minecraft:iron_ingot 10");
        setStatus("أُعطي 10 آيرون -> " + target, 0xFF6EE7B7);
    }

    private String resolveTarget() {
        if (this.targetPlayerBox == null) {
            return "@s";
        }
        String raw = this.targetPlayerBox.getValue().trim();
        return raw.isEmpty() ? "@s" : raw;
    }

    private void sendCommand(String command) {
        if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) {
            this.minecraft.player.connection.sendCommand(command);
        }
    }

    private void setStatus(String message, int color) {
        this.statusMessage = message;
        this.statusColor = color;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);

        // إطار مساعد لحقل اسم اللاعب في المعاينة واللعبة
        graphics.fill(left + 14, top + 36, left + 240, top + 56, 0xFF0B1220);
        graphics.outline(left + 14, top + 36, 226, 20, 0xFF334155);

        graphics.text(this.font, Component.literal("إدارة صحة اللاعبين والمكافآت"), left + 14, top + 14, 0xFF6EE7B7, false);

        if (!this.statusMessage.isEmpty()) {
            graphics.text(this.font, Component.literal(this.statusMessage), left + 14, top + PANEL_HEIGHT - 22, this.statusColor, false);
        }

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
