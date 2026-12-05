package com.chikmet.client.mixin;

import com.chikmet.client.module.GameTimer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityHitboxMixin {
    private static boolean inVelocity;

    public EntityHitboxMixin() {
        super();
    }

    @Inject(method = "setVelocityClient", at = @At("HEAD"), cancellable = true)
    private void onSetVelocityClient(double x, double y, double z, CallbackInfo ci) {
        if (GameTimer.j7f0e43d4 == null || inVelocity) {
            return;
        }
        if (!GameTimer.j7f0e43d4.isEnabled()) {
            return;
        }
        double timer = GameTimer.j7f0e43d4.d8f6cbe68();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player != (Entity) (Object) this) {
            return;
        }
        double newX = x * timer;
        double newZ = z * timer;
        if (newX == x && newZ == z) {
            return;
        }
        ci.cancel();
        inVelocity = true;
        try {
            ((Entity) (Object) this).setVelocityClient(newX, y * timer, newZ);
        } finally {
            inVelocity = false;
        }
    }
}
