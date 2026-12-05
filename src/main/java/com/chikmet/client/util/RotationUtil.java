package com.chikmet.client.util;

import com.chikmet.client.ChikmetClient;
import com.chikmet.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class RotationUtil {
    private static double lastX;
    private static double lastY;
    private static double lastZ;
    private static boolean initialized;

    private RotationUtil() {
        super();
    }

    public static void d6cf137a8(MinecraftClient mc) {
        if (mc == null) {
            return;
        }
        ClientPlayerEntity player = mc.player;
        if (player == null) {
            initialized = false;
            return;
        }
        if (player.getHealth() <= 0.0f) {
            disableAllModules();
            initialized = false;
            return;
        }
        Vec3d pos = player.getPos();
        if (initialized) {
            double dx = Math.abs(pos.x - lastX);
            double dy = Math.abs(pos.y - lastY);
            double dz = Math.abs(pos.z - lastZ);
            if (dx + dy + dz > 64.0) {
                disableAllModules();
            }
        }
        lastX = pos.x;
        lastY = pos.y;
        lastZ = pos.z;
        initialized = true;
    }

    private static void disableAllModules() {
        ChikmetClient client = ChikmetClient.INSTANCE;
        if (client == null || client.j26b605c4 == null) {
            return;
        }
        for (Module module : client.j26b605c4.d533c1b0()) {
            module.setEnabled(false);
        }
    }
}
