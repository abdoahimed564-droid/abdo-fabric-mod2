package com.abdo.emerald_forge.client.gui;

import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ArBroadcastGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 236;
    private static final int PANEL_HEIGHT = 224;

    private EditBox titleInput;

    public ArBroadcastGuiScreen() {
        super(Component.literal("مركز الرسائل والعناوين"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.titleInput = new EditBox(this.font, left + 14, top + 30, 208, 20, Component.literal("اكتب العنوان هنا"));
        this.titleInput.setMaxLength(120);
        this.titleInput.setHint(Component.literal("اكتب رسالة العنوان..."));
        this.addRenderableWidget(this.titleInput);

        this.addRenderableWidget(Button.builder(Component.literal("إرسال عنوان"), button -> {
            if (this.titleInput != null) {
                String text = this.titleInput.getValue().trim();
                if (!text.isEmpty()) {
                    String safeText = text.replace("\\", "\\\\").replace("\"", "\\\"");
                    sendCmd("title @a title {\"text\":\"" + safeText + "\",\"color\":\"gold\",\"bold\":true}");
                }
            }
        }).bounds(left + 14, top + 56, 208, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("أهلا بكم"), button -> sendCmd("title @a title {\"text\":\"أهلا بكم في السيرفر\",\"color\":\"gold\",\"bold\":true}")).bounds(left + 14, top + 84, 98, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("بدء المسابقة"), button -> sendCmd("title @a title {\"text\":\"بدأت المسابقة الآن\",\"color\":\"green\",\"bold\":true}")).bounds(left + 124, top + 84, 98, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("استعدوا للحدث"), button -> sendCmd("title @a title {\"text\":\"استعدوا للحدث الكبير\",\"color\":\"aqua\",\"bold\":true}")).bounds(left + 14, top + 110, 98, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إعادة تشغيل"), button -> sendCmd("title @a title {\"text\":\"إعادة تشغيل قريبة\",\"color\":\"red\",\"bold\":true}")).bounds(left + 124, top + 110, 98, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("حفظ العالم"), button -> sendCmd("title @a title {\"text\":\"جاري حفظ العالم\",\"color\":\"yellow\",\"bold\":true}")).bounds(left + 14, top + 136, 98, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("صوت تنبيه"), button -> sendCmd("playsound minecraft:block.bell.use master @a")).bounds(left + 124, top + 136, 98, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("رجوع للإدارة"), button -> openAdminHub()).bounds(left + 14, top + 172, 208, 20).build());
    }

    private void openAdminHub() {
        if (this.minecraft == null) {
            return;
        }
        Screen target = new ArAdminHubScreen();
        if (tryInvokeSetScreen(this.minecraft, target)) {
            return;
        }
        if (this.minecraft.gui != null && tryInvokeSetScreen(this.minecraft.gui, target)) {
            return;
        }
        onClose();
    }

    private boolean tryInvokeSetScreen(Object owner, Screen screen) {
        String[] candidates = {"setScreen", "pushScreen", "openScreen"};
        for (String name : candidates) {
            for (Method method : owner.getClass().getMethods()) {
                if (method.getName().equals(name) && method.getParameterCount() == 1) {
                    try {
                        method.invoke(owner, screen);
                        return true;
                    } catch (ReflectiveOperationException ignored) {
                    }
                }
            }
        }
        return false;
    }

    private void sendCmd(String command) {
        if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) {
            this.minecraft.player.connection.sendCommand(command);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE81F1406);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFFF59E0B);
        graphics.text(this.font, Component.literal("رسائل تظهر بشاشة الجميع"), left + 14, top + 14, 0xFFFDE68A, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
