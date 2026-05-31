package dev.ryorin.southkillsay.mixin;

import dev.ryorin.southkillsay.SouthKillSay;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerInteractEntityC2SPacket.class)
public abstract class AttackMixin {
	@Shadow private int entityId;
	@Inject(method = "write", at = @At("HEAD"))
	private void onWrite(PacketByteBuf buf, CallbackInfo ci) {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client != null && client.world != null) {
			Entity target = client.world.getEntityById(this.entityId);
			if (target instanceof PlayerEntity player) {
				SouthKillSay.MANAGER.addTarget(player.getUuid());
			}
		}
	}
}