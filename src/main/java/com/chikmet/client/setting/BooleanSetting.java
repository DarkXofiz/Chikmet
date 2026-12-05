package com.chikmet.client.setting;

public class BooleanSetting extends Setting {
    private boolean value;
    private final boolean defaultValue;
    private Runnable onChange;

    public BooleanSetting(String name, boolean defaultValue) {
        super(name);
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public boolean dd1b7db25() {
        return this.value;
    }

    public boolean getValue() {
        return this.value;
    }

    public void d936889df(boolean val) {
        this.value = val;
        if (this.onChange != null) {
            this.onChange.run();
        }
    }

    public void setValue(boolean val) {
        this.d936889df(val);
    }

    public void dfe047a55(Runnable runnable) {
        this.onChange = runnable;
    }

    public void d788ed6b5() {
        this.value = this.defaultValue;
    }
}
