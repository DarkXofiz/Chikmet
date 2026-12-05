package com.chikmet.client.setting;

public class ModeSetting extends Setting {
    private String currentMode;
    private final String[] modes;
    private int index;
    private final String defaultMode;

    public ModeSetting(String name, String defaultMode, String[] modes) {
        super(name);
        this.defaultMode = defaultMode;
        this.currentMode = defaultMode;
        this.modes = modes;
        for (int i = 0; i < modes.length; ++i) {
            if (modes[i].equalsIgnoreCase(defaultMode)) {
                this.index = i;
                break;
            }
        }
    }

    public String d30c9fc01() {
        return this.currentMode;
    }

    public String getMode() {
        return this.currentMode;
    }

    public String[] getModes() {
        return this.modes;
    }

    public void d7cf4c495(String mode) {
        for (int i = 0; i < this.modes.length; ++i) {
            if (this.modes[i].equalsIgnoreCase(mode)) {
                this.currentMode = this.modes[i];
                this.index = i;
                return;
            }
        }
    }

    public void setMode(String mode) {
        this.d7cf4c495(mode);
    }

    public void da2deaecc() {
        this.index++;
        if (this.index >= this.modes.length) {
            this.index = 0;
        }
        this.currentMode = this.modes[this.index];
    }

    public void cycle() {
        this.da2deaecc();
    }

    public void d788ed6b5() {
        this.currentMode = this.defaultMode;
        for (int i = 0; i < this.modes.length; ++i) {
            if (this.modes[i].equalsIgnoreCase(this.defaultMode)) {
                this.index = i;
                return;
            }
        }
    }
}
