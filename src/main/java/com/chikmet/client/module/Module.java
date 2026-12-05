package com.chikmet.client.module;

import com.chikmet.client.setting.BooleanSetting;
import com.chikmet.client.setting.ModeSetting;
import com.chikmet.client.setting.NumberSetting;
import com.chikmet.client.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public abstract class Module {
    private String name;
    private Kind category;
    private boolean enabled;
    private int key;
    public boolean j2c4023f7;
    private final List<Setting> settings;

    protected MinecraftClient dad6f3396() {
        return MinecraftClient.getInstance();
    }

    protected MinecraftClient mc() {
        return MinecraftClient.getInstance();
    }

    public Module(String name, Kind category) {
        this.key = 0;
        this.j2c4023f7 = false;
        this.settings = new ArrayList<>();
        this.name = name;
        this.category = category;
    }

    public void d5cfac949(Setting setting) {
        this.settings.add(setting);
    }

    public void addSetting(Setting setting) {
        this.settings.add(setting);
    }

    public List<Setting> df5422e69() {
        return this.settings;
    }

    public List<Setting> getSettings() {
        return this.settings;
    }

    public String da7b0293b() {
        return this.name;
    }

    public String getName() {
        return this.name;
    }

    public Kind d32466594() {
        return this.category;
    }

    public Kind getCategory() {
        return this.category;
    }

    public boolean dfb2d81ba() {
        return this.enabled;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void d2eca85a6(boolean enabled) {
        this.enabled = enabled;
        if (enabled) {
            this.d6603644e();
        } else {
            this.d22c6f22();
        }
    }

    public void setEnabled(boolean enabled) {
        this.d2eca85a6(enabled);
    }

    public int d571e72c1() {
        return this.key;
    }

    public int getKey() {
        return this.key;
    }

    public void d2315cd69(int key) {
        this.key = key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public void dc1d9d975() {
        this.setEnabled(!this.enabled);
    }

    public void toggle() {
        this.dc1d9d975();
    }

    public boolean d96e54558() {
        return false;
    }

    protected void d6603644e() {
        this.onEnable();
    }

    protected void onEnable() {
    }

    protected void d22c6f22() {
        this.onDisable();
    }

    protected void onDisable() {
    }

    public void ddfbe798e() {
        this.onUpdate();
    }

    public void onUpdate() {
    }

    public void d3fd64b48(float tickDelta) {
        this.onRender(tickDelta);
    }

    public void onRender(float tickDelta) {
    }

    public void da134de78() {
        this.enabled = false;
        this.key = 0;
        for (Setting s : this.settings) {
            if (s instanceof BooleanSetting) {
                ((BooleanSetting) s).d788ed6b5();
            } else if (s instanceof NumberSetting) {
                ((NumberSetting) s).d788ed6b5();
            } else if (s instanceof ModeSetting) {
                ((ModeSetting) s).d788ed6b5();
            }
        }
    }

    public enum Kind {
        jc82fd48a("Combat"),
        jde2f8342("Render"),
        jb6475520("Misc");

        private final String displayName;

        Kind(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public static Kind[] dd73e9ee5() {
            return values();
        }

        public static Kind d25510a56(String name) {
            return valueOf(name);
        }
    }
}
