package com.chikmet.client.mixin;

import com.chikmet.client.module.TargetValidator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
    private static boolean mouseAction;

    public MouseMixin() {
        super();
    }

    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
        if (button != 2 || action != 1) {
            return;
        }
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            ClientPlayerEntity player = mc.player;
            if (player == null || mc.world == null) {
                return;
            }
            Entity target = null;
            if (mc.crosshairTarget instanceof EntityHitResult) {
                target = ((EntityHitResult) mc.crosshairTarget).getEntity();
            }
            if (target == null || target == player) {
                target = TargetValidator.d59cf5d4d(mc, 6.0);
            }
            if (target == null || target == player) {
                return;
            }
            TargetValidator.d56c9b93d(target, target.getEntityName());
            mouseAction = true;
        } catch (Throwable ignored) {
        }
    }
}
