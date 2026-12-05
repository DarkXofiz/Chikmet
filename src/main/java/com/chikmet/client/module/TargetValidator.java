package com.chikmet.client.module;

import com.chikmet.client.setting.BooleanSetting;
import com.chikmet.client.setting.Setting;
import com.chikmet.client.util.AnimationUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;

public class TargetValidator extends Module {
    public static final Map<String, String> targetMap = new LinkedHashMap<>();
    private final List<Setting> dynamicSettings = new ArrayList<>();
    private static boolean dirty = true;

    public TargetValidator() {
        super("Targets", Module.Kind.jb6475520);
    }

    public static boolean isWhitelisted(Entity entity) {
        if (entity == null) {
            return false;
        }
        try {
            return targetMap.containsKey(entity.getUuid().toString());
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean dda160347(Entity entity) {
        return isWhitelisted(entity);
    }

    public static boolean d56c9b93d(Entity entity, String name) {
        if (entity == null) {
            return false;
        }
        try {
            String uuid = entity.getUuid().toString();
            synchronized (targetMap) {
                if (targetMap.remove(uuid) == null) {
                    targetMap.put(uuid, name != null ? name : "");
                }
            }
            dirty = true;
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean d4f99dd33(Entity entity) {
        if (entity == null) {
            return false;
        }
        try {
            String uuid = entity.getUuid().toString();
            synchronized (targetMap) {
                if (targetMap.remove(uuid) == null) {
                    targetMap.put(uuid, "");
                }
            }
            dirty = true;
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void refreshDynamicSettings() {
        this.dynamicSettings.clear();
        synchronized (targetMap) {
            for (Map.Entry<String, String> entry : targetMap.entrySet()) {
                String uuid = entry.getKey();
                String name = entry.getValue();
                if (name == null || name.isEmpty()) {
                    name = uuid.length() > 8 ? uuid.substring(0, 8) : uuid;
                }
                BooleanSetting setting = new BooleanSetting(name, true);
                final String fUuid = uuid;
                setting.dfe047a55(() -> removeTarget(fUuid));
                this.dynamicSettings.add(setting);
            }
        }
        dirty = false;
    }

    @Override
    public List<Setting> df5422e69() {
        if (dirty) {
            this.refreshDynamicSettings();
        }
        return AnimationUtil.db9e48308(this.dynamicSettings);
    }

    public static PlayerEntity d59cf5d4d(MinecraftClient mc, double range) {
        if (mc == null) {
            return null;
        }
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null) {
            return null;
        }
        try {
            Box box = new Box(player.getX() - range, player.getY() - range, player.getZ() - range,
                    player.getX() + range, player.getY() + range, player.getZ() + range);
            List<Entity> list = mc.world.getOtherEntities(player, box, null);
            PlayerEntity closest = null;
            double minDist = Double.MAX_VALUE;
            for (Entity e : list) {
                if (!(e instanceof PlayerEntity) || e == player) continue;
                PlayerEntity other = (PlayerEntity) e;
                double dx = other.getX() - player.getX();
                double dy = other.getY() - player.getY();
                double dz = other.getZ() - player.getZ();
                double dist = dx * dx + dy * dy + dz * dz;
                if (dist < minDist) {
                    minDist = dist;
                    closest = other;
                }
            }
            return closest;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static void removeTarget(String uuid) {
        synchronized (targetMap) {
            targetMap.remove(uuid);
        }
        dirty = true;
    }
}
