package com.chikmet.client.setting;

public class NumberSetting extends Setting {
    private double value;
    private double min;
    private double max;
    private double increment;
    private final double defaultValue;

    public NumberSetting(String name, double defaultValue, double min, double max, double increment) {
        super(name);
        this.defaultValue = defaultValue;
        this.value = defaultValue;
        this.min = min;
        this.max = max;
        this.increment = increment;
    }

    public double dd1b7db0f() {
        return this.value;
    }

    public double getValue() {
        return this.value;
    }

    public void d93683749(double val) {
        this.value = val;
    }

    public void setValue(double val) {
        this.value = val;
    }

    public double d7d2561f0() {
        return this.min;
    }

    public double getMin() {
        return this.min;
    }

    public double d700b8802() {
        return this.max;
    }

    public double getMax() {
        return this.max;
    }

    public double d977af10d() {
        return this.increment;
    }

    public double getIncrement() {
        return this.increment;
    }

    public void d788ed6b5() {
        this.value = this.defaultValue;
    }
}
