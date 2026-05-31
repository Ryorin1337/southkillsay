package dev.ryorin.southkillsay;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KeyHandler {
    public static void register() {
        KeyBinding toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.southkillsay.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_I, "category.southkillsay"));

        KeyBinding reloadKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.southkillsay.reload", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O, "category.southkillsay"));

        KeyBinding setKillSayModeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.southkillsay.setChatModeKey", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "category.southkillsay"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                SouthKillSay.MANAGER.toggle();
            }
            while (reloadKey.wasPressed()) {
                SouthKillSay.MANAGER.reloadMessages();
            }
            while (setKillSayModeKey.wasPressed()) {
                SouthKillSay.MANAGER.togglePacketSay();
            }
        });
    }
}
