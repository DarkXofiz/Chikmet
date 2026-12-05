package com.chikmet.client.mixin;

import com.chikmet.client.module.FrameState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class PlayerSwingMixin {
    private static long lastSwingTime = -1L;
    private static float prevYaw;
    private static float prevPitch;
    private static boolean modified;

    public PlayerSwingMixin() {
        super();
    }

    @Inject(method = "swingHand", at = @At("HEAD"))
    private void onSwingHandHead(Hand hand, CallbackInfo ci) {
        long now = System.currentTimeMillis();
        if (now - lastSwingTime < 40L) {
            return;
        }
        float targetYaw = FrameState.State.j6d6f8a6;
        if (Float.isNaN(targetYaw)) {
            return;
        }
        lastSwingTime = now;
        ClientPlayerEntity player = (ClientPlayerEntity) (Object) this;
        float factor1 = FrameState.State.jcbe86454;
        float factor2 = FrameState.State.j6b5232ce;
        float offset = (float) (Math.sin((double) now * 0.0013 + (double) factor1 * 0.7) * 2.2) * factor2;
        if (FrameState.State.j1aa3d920 && Math.abs(FrameState.State.j88852c7d) > 18.0f) {
            prevYaw = player.getYaw();
            prevPitch = player.getPitch();
            player.setYaw(targetYaw + offset * 0.4f);
            player.setPitch(FrameState.State.jde77f937 + offset * 0.2f);
            modified = true;
        } else {
            player.setYaw(targetYaw + offset * 0.7f);
            player.setPitch(FrameState.State.jde77f937 + offset * 0.35f);
        }
    }

    @Inject(method = "swingHand", at = @At("RETURN"))
    private void onSwingHandReturn(Hand hand, CallbackInfo ci) {
        if (!modified) {
            return;
        }
        modified = false;
        ClientPlayerEntity player = (ClientPlayerEntity) (Object) this;
        player.setYaw(prevYaw);
        player.setPitch(prevPitch);
    }
}
