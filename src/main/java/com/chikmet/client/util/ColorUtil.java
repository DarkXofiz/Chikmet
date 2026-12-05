package com.chikmet.client.util;

import com.chikmet.client.util.RotationUtil;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public final class ColorUtil implements ClientTickEvents.EndTick {
    public ColorUtil() {
        super();
    }

    @Override
    public void onEndTick(MinecraftClient client) {
        RotationUtil.d6cf137a8(client);
    }
}
