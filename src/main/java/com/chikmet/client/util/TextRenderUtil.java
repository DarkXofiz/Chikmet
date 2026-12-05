package com.chikmet.client.util;

import com.chikmet.client.mixin.MouseScrollMixin;
import com.chikmet.client.mixin.MinecraftClientMixin;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.MinecraftClient;

public final class TextRenderUtil {
    public static final HashMap<Integer, Boolean> j6b2c03fe = new HashMap<>();
    public static final ExecutorService jaa67997f = Executors.newFixedThreadPool(2);

    public TextRenderUtil() {
        super();
    }

    private static MouseScrollMixin getMouse() {
        return (MouseScrollMixin) ((MinecraftClientMixin) MinecraftClient.getInstance()).d84a5f9ad();
    }

    public static boolean d1d7f16f3(int button) {
        Boolean state = j6b2c03fe.get(button);
        return state != null && state;
    }

    public static void d4ac2077b(int button) {
        MinecraftClient mc = MinecraftClient.getInstance();
        j6b2c03fe.put(button, true);
        getMouse().d6935ce85(mc.getWindow().getHandle(), button, 1, 0);
    }

    public static void def017122(int button) {
        MinecraftClient mc = MinecraftClient.getInstance();
        j6b2c03fe.put(button, false);
        getMouse().d6935ce85(mc.getWindow().getHandle(), button, 0, 0);
    }

    public static void d297f129(int button, int delayMs) {
        jaa67997f.submit(() -> d5d0ab298(button, delayMs));
    }

    public static void ddf0d251a(int button) {
        d297f129(button, 35);
    }

    private static void d5d0ab298(int button, int delayMs) {
        try {
            d4ac2077b(button);
            Thread.sleep((long) delayMs);
            def017122(button);
        } catch (InterruptedException ignored) {
        }
    }
}
