package dev.ryorin.southkillsay;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import dev.ryorin.southkillsay.utils.ChatUtils;
import dev.ryorin.southkillsay.utils.fileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class KillSayManager {
    private final Path configPath = MinecraftClient.getInstance().runDirectory.toPath()
            .resolve("Southside-nextgen").resolve("killsay.txt");

    private final List<String> messages = new ArrayList<>();
    private final Set<UUID> trackedPlayers = new HashSet<>();
    private int currentIndex = 0;
    private boolean enabled = fileUtils.Enable;
    private boolean usePacketSay = fileUtils.UsePacketSay;

    public void applyConfig() {
        this.enabled = fileUtils.Enable;
        this.usePacketSay = fileUtils.UsePacketSay;
    }

    public void toggle() {
        this.enabled = !this.enabled;
        fileUtils.Enable = this.enabled;
        fileUtils.saveConfig();
        sendFeedback(Text.translatable("message.southkillsay.status", stateText(this.enabled)));
    }

    public void togglePacketSay() {
        this.usePacketSay = !this.usePacketSay;
        fileUtils.UsePacketSay = this.usePacketSay;
        fileUtils.saveConfig();
        sendFeedback(Text.translatable("message.southkillsay.mode", modeText(this.usePacketSay)));
    }

    public void reloadMessages() {
        try {
            if (!Files.exists(configPath)) {
                fileUtils.releaseKillSay();
            }
            List<String> lines = Files.readAllLines(configPath);
            messages.clear();
            for (String line : lines) {
                if (!line.startsWith("#") && !line.isBlank()) {
                    messages.add(line);
                }
            }
            currentIndex = 0;
            sendFeedback(Text.translatable("message.southkillsay.reload.success", messages.size()).formatted(Formatting.AQUA));
        } catch (IOException e) {
            sendFeedback(Text.translatable("message.southkillsay.reload.failure").formatted(Formatting.DARK_RED));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addTarget(UUID uuid) {
        if (enabled) {
            trackedPlayers.add(uuid);
        }
    }

    public void handleRemoval(UUID uuid, String name) {
        if (enabled && trackedPlayers.remove(uuid)) {
            say(name);
        }
    }

    private void say(String name) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (messages.isEmpty() || client.player == null || name.isBlank()) {
            return;
        }

        String msg = messages.get(currentIndex % messages.size()).replace("{name}", name);
        if (this.usePacketSay) {
            ChatUtils.sendMessage(msg);
            currentIndex++;
            return;
        }

        client.player.networkHandler.sendChatMessage(msg);
        currentIndex++;
    }

    private Text stateText(boolean enabled) {
        return Text.translatable(enabled ? "message.southkillsay.state.enabled" : "message.southkillsay.state.disabled")
                .formatted(enabled ? Formatting.GREEN : Formatting.RED);
    }

    private Text modeText(boolean usePacketSay) {
        return Text.translatable(usePacketSay ? "message.southkillsay.mode.packet" : "message.southkillsay.mode.chat")
                .formatted(usePacketSay ? Formatting.RED : Formatting.GREEN);
    }

    private void sendFeedback(Text message) {
        if (MinecraftClient.getInstance().player != null) {
            MinecraftClient.getInstance().player.sendMessage(
                    Text.empty()
                            .append(Text.translatable("message.southkillsay.prefix").formatted(Formatting.GRAY))
                            .append(message),
                    false
            );
        }
    }
}
