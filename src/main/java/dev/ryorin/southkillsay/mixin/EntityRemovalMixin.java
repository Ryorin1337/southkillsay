package dev.ryorin.southkillsay.mixin;

import dev.ryorin.southkillsay.SouthKillSay;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityRemovalMixin {

    @Inject(method = "onRemoved", at = @At("HEAD"))
    private void onRemoved(CallbackInfo ci) {
        Object self = (Object) this;
        if (self instanceof PlayerEntity player) {
            SouthKillSay.MANAGER.handleRemoval(player.getUuid(), player.getName().getString());
        }
    }
}