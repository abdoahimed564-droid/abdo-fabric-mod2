package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DashSettingsMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 300;
    private static final int PANEL_HEIGHT = 248;
    private static final int MIN_POWER = 1;
    private static final int MAX_POWER = 100;

    private EditBox powerBox;
    private int currentPower = 8;
    private boolean safeFallEnabled = false;
    private String statusMessage = "";
    private int statusColor = 0xFFBAE6FD;

    public DashSettingsMenuScreen() {
        super(Component.literal("إعدادات أداة الدفعة"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // حقل إدخال قوة الدفعة بالأرقام + زر تطبيق
        this.powerBox = new EditBox(this.font, left + 14, top + 54, 186, 20, Component.literal("قوة الدفعة"));
        this.powerBox.setMaxLength(3);
        this.powerBox.setFilter(text -> text.matches("\\d*"));
        this.powerBox.setValue(String.valueOf(this.currentPower));
        this.powerBox.setHint(Component.literal("اكتب رقم (1 - 100)"));
        this.addRenderableWidget(this.powerBox);

        this.addRenderableWidget(Button.builder(Component.literal("تطبيق"), button -> applyCustomPower())
                .bounds(left + 206, top + 54, 80, 20).build());

        // أزرار القوى الجاهزة (صف 1)
        this.addRenderableWidget(Button.builder(Component.literal("خفيفة (4)"), button -> selectPreset(4, "proc_dash_set_4"))
                .bounds(left + 14, top + 82, 132, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("متوسطة (8)"), button -> selectPreset(8, "proc_dash_set_8"))
                .bounds(left + 154, top + 82, 132, 20).build());

        // أزرار القوى الجاهزة (صف 2)
        this.addRenderableWidget(Button.builder(Component.literal("قوية (14)"), button -> selectPreset(14, "proc_dash_set_14"))
                .bounds(left + 14, top + 108, 132, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("خارقة (22)"), button -> selectPreset(22, "proc_dash_set_22"))
                .bounds(left + 154, top + 108, 132, 20).build());

        // الحماية والمؤثرات
        this.addRenderableWidget(Button.builder(Component.literal("هبوط بطيء: تشغيل"), button -> toggleSafeFall())
                .bounds(left + 14, top + 154, 272, 20).build());

        // إغلاق
        this.addRenderableWidget(Button.builder(Component.literal("إغلاق"), button -> this.onClose())
                .bounds(left + 14, top + 182, 272, 20).build());
    }

    private void applyCustomPower() {
        if (this.powerBox == null) {
            return;
        }
        String raw = this.powerBox.getValue().trim();
        if (raw.isEmpty()) {
            setStatus("اكتب رقماً أولاً", 0xFFF87171);
            return;
        }

        int parsed;
        try {
            parsed = Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            setStatus("رقم غير صالح", 0xFFF87171);
            return;
        }

        int clamped = Math.max(MIN_POWER, Math.min(MAX_POWER, parsed));
        this.currentPower = clamped;
        this.powerBox.setValue(String.valueOf(clamped));

        // إرسال القيمة عبر الـ procedure payload (عدّل الـ receiver في السيرفر لقراءة الرقم)
        ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_dash_set_" + clamped));
        setStatus("تم ضبط قوة الدفعة: " + clamped, 0xFF34D399);
    }

    private void selectPreset(int power, String procedureId) {
        this.currentPower = power;
        if (this.powerBox != null) {
            this.powerBox.setValue(String.valueOf(power));
        }
        ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload(procedureId));
        setStatus("تم اختيار قوة جاهزة: " + power, 0xFF38BDF8);
    }

    private void toggleSafeFall() {
        this.safeFallEnabled = !this.safeFallEnabled;
        String proc = this.safeFallEnabled ? "proc_dash_safe_on" : "proc_dash_safe_off";
        ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload(proc));
        setStatus(this.safeFallEnabled ? "الهبوط البطيء: مفعّل" : "الهبوط البطيء: متوقف", 0xFFA78BFA);
    }

    private void setStatus(String message, int color) {
        this.statusMessage = message;
        this.statusColor = color;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // خلفية اللوحة وإطارها
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);

        // إطار مساعد لحقل الرقم في المعاينة واللعبة
        graphics.fill(left + 14, top + 54, left + 200, top + 74, 0xFF0B1220);
        graphics.outline(left + 14, top + 54, 186, 20, 0xFF334155);

        graphics.text(this.font, Component.literal("اضبط قوة الدفعة والحماية والمؤثرات"), left + 14, top + 14, 0xFFBAE6FD, false);
        graphics.text(this.font, Component.literal("قوة الدفعة (رقم مخصص أو جاهز):"), left + 14, top + 36, 0xFF38BDF8, false);
        graphics.text(this.font, Component.literal("الحماية والمؤثرات البصرية:"), left + 14, top + 136, 0xFF38BDF8, false);

        if (!this.statusMessage.isEmpty()) {
            graphics.text(this.font, Component.literal(this.statusMessage), left + 14, top + PANEL_HEIGHT - 20, this.statusColor, false);
        }

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
