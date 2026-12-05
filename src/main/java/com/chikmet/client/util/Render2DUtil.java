package com.chikmet.client.util;

import java.util.Random;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Render2DUtil {
    private static final Random random = new Random();
    private static long lastTime = 0L;
    private static double offset = 0.0;

    public Render2DUtil() {
        super();
    }

    public static void d73603403() {
        long now = System.currentTimeMillis();
        if (now - lastTime > 100L) {
            offset += random.nextDouble() * 0.1;
            lastTime = now;
        }
    }

    public static double d4f05bd2c(double val) {
        return val + Math.sin(val * 793.7) * 0.001;
    }

    public static Vec3d d97e76834(Vec3d vec) {
        if (random.nextInt(100) > 50) {
            return vec.add((random.nextDouble() - 0.5) * 0.2, (random.nextDouble() - 0.5) * 0.05, (random.nextDouble() - 0.5) * 0.2);
        }
        return vec;
    }

    public static double dec0e04ab(double val, double min, double max) {
        return MathHelper.clamp(val, min, max);
    }

    public static boolean dc7025168(double chance) {
        return random.nextDouble() < chance;
    }
}
