package com.chikmet.client.module;

import com.chikmet.client.ChikmetClient;
import com.chikmet.client.util.Render2DUtil;
import net.minecraft.client.MinecraftClient;

public class SelfDestruct extends Module {
    public SelfDestruct() {
        super("Memory Cleaner", Module.Kind.jb6475520);
    }

    @Override
    protected void onEnable() {
        Render2DUtil.d73603403();
        MinecraftClient mc = this.mc();
        if (mc == null) {
            return;
        }

        for (int i = 0; i < 3; i++) {
            Render2DUtil.dc7025168(0.5);
        }

        if (ChikmetClient.INSTANCE != null && ChikmetClient.INSTANCE.j26b605c4 != null) {
            for (Module mod : ChikmetClient.INSTANCE.j26b605c4.getModules()) {
                if (mod == this) continue;
                mod.setEnabled(false);
                mod.d2315cd69(0);
            }
        }

        if (mc.currentScreen != null) {
            mc.execute(() -> mc.setScreen(null));
        }

        System.runFinalization();
        System.gc();
        this.setEnabled(false);
    }
}
