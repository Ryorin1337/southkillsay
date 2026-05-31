package dev.ryorin.southkillsay.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.message.ArgumentSignatureDataMap;
import net.minecraft.network.message.LastSeenMessageList;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;

import java.time.Instant;
import java.util.BitSet;

public class ChatUtils {
    public static void sendMessage(String message) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.getNetworkHandler() == null) return;

        ClientPlayNetworkHandler handler = client.getNetworkHandler();
        Instant now = Instant.now();
        long salt = net.minecraft.util.math.random.Random.create().nextLong();

        try {
            if (message.startsWith("/")) {
                String command = message.substring(1);
                CommandExecutionC2SPacket packet = new CommandExecutionC2SPacket(
                        command
                );
                handler.getConnection().send(packet);
            } else {
                ChatMessageC2SPacket packet = new ChatMessageC2SPacket(
                        message,
                        now,
                        salt,
                        null,
                        new LastSeenMessageList.Acknowledgment(0, new BitSet())
                );
                handler.getConnection().send(packet);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}