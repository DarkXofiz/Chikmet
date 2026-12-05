package com.chikmet.client.mixin;

import com.chikmet.client.module.AutoMace;
import com.chikmet.client.module.FastAttack;
import com.chikmet.client.module.TargetValidator;
import com.chikmet.client.module.Module;
import com.chikmet.client.module.ColorTheme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    private static float lastHealth;
    private static double lastPosX;
    private static double lastPosY;
    private static double lastPosZ;
    private static boolean initialized;

    public ClientPlayerEntityMixin() {
        super();
    }

    private static boolean shouldTriggerFastAttack(ClientPlayerEntity player) {
        float health = player.getHealth();
        Vec3d pos = player.getPos();
        boolean triggered = false;
        if (!initialized && lastHealth > 0.0f && health <= 0.0f) {
            if (Math.abs(pos.x - lastPosX) + Math.abs(pos.y - lastPosY) + Math.abs(pos.z - lastPosZ) > 64.0) {
                triggered = true;
            }
        }
        lastHealth = health;
        lastPosX = pos.x;
        lastPosY = pos.y;
        lastPosZ = pos.z;
        initialized = true;
        return triggered;
    }

    public static int getPriority(Module module) {
        if (module == null) {
            return 0;
        }
        if (module instanceof TargetValidator || module == ColorTheme.getInstance()) {
            return 14;
        }
        return 0;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) {
                return;
            }
            ClientPlayerEntity player = mc.player;
            if (shouldTriggerFastAttack(player) && FastAttack.j2f6bf484 != null && !FastAttack.j2f6bf484.isEnabled()) {
                FastAttack.j2f6bf484.setEnabled(true);
            }
            AutoMace.checkAndAttack(mc);
        } catch (Throwable ignored) {
        }
    }
}
