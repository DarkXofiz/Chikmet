package com.chikmet.client.module;

import com.chikmet.client.module.FrameState;
import com.chikmet.client.module.Module;
import com.chikmet.client.setting.NumberSetting;

public class GameTimer extends Module {
    public static GameTimer j7f0e43d4;
    public final NumberSetting j43a748d;

    public GameTimer() {
        super("3", Module.Kind.jb6475520);
        this.j43a748d = new NumberSetting("Timer", 21.0, 0.0, 21.0, 1.0);
        this.addSetting(this.j43a748d);
        j7f0e43d4 = this;
    }

    public double d8f6cbe68() {
        if (FrameState.State.db425f566()) {
            return 1.0;
        }
        double val = this.j43a748d.getValue();
        return Math.max(0.0, Math.min(1.0, (21.0 - val) / 21.0));
    }
}
