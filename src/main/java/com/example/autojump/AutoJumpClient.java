package com.example.autojump;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AutoJumpClient implements ClientModInitializer {
    public static boolean enabled = false;
    public static int intervalSeconds = 5;
    private static int ticks = 0;

    public static void resetTimer() {
        ticks = 0;
    }

    @Override
    public void onInitializeClient() {
        KeyBinding toggleKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.autojump.toggle", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_J, "category.autojump"));
        KeyBinding menuKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.autojump.menu", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K, "category.autojump"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                resetTimer();
                client.player.sendMessage(
                    Text.literal("AutoJump: " + (enabled ? "ON" : "OFF")), true);
            }
            while (menuKey.wasPressed()) {
                client.setScreen(new AutoJumpScreen());
            }

            if (!enabled) return;

            ticks++;
            if (ticks >= intervalSeconds * 20) {
                client.options.jumpKey.setPressed(true);
                ticks = 0;
            } else if (ticks == 2) {
                client.options.jumpKey.setPressed(false);
            }
        });
    }
}
