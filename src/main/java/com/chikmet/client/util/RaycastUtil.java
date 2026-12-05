package com.chikmet.client.util;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;

public class RaycastUtil {
    private static final Map<Entity, Box> hitboxMap = new WeakHashMap<>();

    private RaycastUtil() {
        super();
    }

    public static void dbb63aeb8(Entity entity, Box box) {
        hitboxMap.put(entity, box);
    }

    public static Box d3e32ee23(Entity entity) {
        return hitboxMap.get(entity);
    }
}
