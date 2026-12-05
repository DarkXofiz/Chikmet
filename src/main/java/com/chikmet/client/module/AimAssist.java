package com.chikmet.client.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AimAssist extends Module {
    public static AimAssist instance;
    private static Entity currentTarget;

    public AimAssist() {
        super("AimAssist", Module.Kind.jb6475520);
        AimAssist.instance = this;
    }

    @Override
    public void onRender(float tickDelta) {
        if (!this.isEnabled()) {
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }

        currentTarget = findTarget(mc, 15.0, currentTarget);
        if (currentTarget == null) {
            return;
        }

        aimAtTarget(mc, currentTarget, tickDelta);
    }

    private static Entity findTarget(MinecraftClient mc, double maxDistance, Entity current) {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null) return null;

        if (current != null && current.isAlive() && (double) player.distanceTo(current) < maxDistance) {
            if (!TargetValidator.dda160347(current)) {
                return current;
            }
        }

        Entity closest = null;
        double closestDist = maxDistance;

        for (Entity entity : mc.world.getEntities()) {
            if (entity == player || !entity.isAlive() || !(entity instanceof PlayerEntity)) {
                continue;
            }
            if (TargetValidator.dda160347(entity)) {
                continue;
            }

            double dist = player.distanceTo(entity);
            if (dist < closestDist) {
                closestDist = dist;
                closest = entity;
            }
        }

        return closest;
    }

    private static void aimAtTarget(MinecraftClient mc, Entity target, float tickDelta) {
        ClientPlayerEntity player = mc.player;
        if (player == null) return;

        Vec3d eyePos = player.getCameraPosVec(tickDelta);
        double targetX = MathHelper.lerp(tickDelta, target.prevX, target.getX());
        double targetY = MathHelper.lerp(tickDelta, target.prevY, target.getY()) + target.getStandingEyeHeight() * 0.85;
        double targetZ = MathHelper.lerp(tickDelta, target.prevZ, target.getZ());

        double diffX = targetX - eyePos.x;
        double diffY = targetY - eyePos.y;
        double diffZ = targetZ - eyePos.z;
        double distHoriz = Math.sqrt(diffX * diffX + diffZ * diffZ);

        if (distHoriz < 0.01) {
            return;
        }

        float targetYaw = MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0f);
        float targetPitch = MathHelper.wrapDegrees((float) -Math.toDegrees(Math.atan2(diffY, distHoriz)));

        float currentYaw = player.getYaw();
        float currentPitch = player.getPitch();

        float deltaYaw = MathHelper.wrapDegrees(targetYaw - currentYaw);
        float deltaPitch = targetPitch - currentPitch;

        float smoothFactor = 0.4f;
        player.setYaw(currentYaw + deltaYaw * smoothFactor);
        player.setPitch(currentPitch + deltaPitch * smoothFactor);
    }
}
