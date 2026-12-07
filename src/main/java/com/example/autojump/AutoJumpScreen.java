package com.example.autojump;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

public class AutoJumpScreen extends Screen {
    private ButtonWidget toggleButton;

    public AutoJumpScreen() {
        super(Text.literal("AutoJump"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2 - 100;
        int cy = this.height / 2 - 30;

        toggleButton = ButtonWidget.builder(label(), btn -> {
            AutoJumpClient.enabled = !AutoJumpClient.enabled;
            AutoJumpClient.resetTimer();
            btn.setMessage(label());
        }).dimensions(cx, cy, 200, 20).build();
        this.addDrawableChild(toggleButton);

        this.addDrawableChild(new SliderWidget(cx, cy + 28, 200, 20,
                sliderText(AutoJumpClient.intervalSeconds),
                (AutoJumpClient.intervalSeconds - 1) / 59.0) {
            @Override
            protected void updateMessage() {
                this.setMessage(sliderText(toSeconds(this.value)));
            }

            @Override
            protected void applyValue() {
                AutoJumpClient.intervalSeconds = toSeconds(this.value);
                AutoJumpClient.resetTimer();
            }
        });

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Gotowe"),
                btn -> this.close()).dimensions(cx, cy + 56, 200, 20).build());
    }

    private static int toSeconds(double v) {
        return 1 + (int) Math.round(v * 59);
    }

    private static Text sliderText(int s) {
        return Text.literal("Skok co: " + s + " s");
    }

    private Text label() {
        return Text.literal("AutoJump: " + (AutoJumpClient.enabled ? "WŁĄCZONY" : "WYŁĄCZONY"));
    }
}
