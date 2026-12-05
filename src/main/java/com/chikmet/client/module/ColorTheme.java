package com.chikmet.client.module;

import com.chikmet.client.setting.BooleanSetting;
import com.chikmet.client.setting.ModeSetting;
import com.chikmet.client.setting.NumberSetting;

import java.awt.Color;

public class ColorTheme extends Module {
    private static ColorTheme instance;

    public final NumberSetting redSetting;
    public final NumberSetting greenSetting;
    public final NumberSetting blueSetting;
    public final NumberSetting opacitySetting;
    public final BooleanSetting breathingSetting;
    public final BooleanSetting rainbowSetting;
    public final BooleanSetting backgroundSetting;
    public final BooleanSetting preventCloseSetting;
    public final NumberSetting roundnessSetting;
    public final ModeSetting animationsSetting;
    public final NumberSetting guiKeySetting;
    public final NumberSetting guiKeyRSetting;

    public ColorTheme() {
        super("Theme Config", Module.Kind.jb6475520);

        this.redSetting = new NumberSetting("Red", 10.0, 0.0, 255.0, 1.0);
        this.greenSetting = new NumberSetting("Green", 10.0, 0.0, 255.0, 1.0);
        this.blueSetting = new NumberSetting("Blue", 24.0, 0.0, 255.0, 1.0);
        this.opacitySetting = new NumberSetting("Opacity", 96.0, 0.0, 255.0, 1.0);
        this.breathingSetting = new BooleanSetting("Breathing", false);
        this.rainbowSetting = new BooleanSetting("Rainbow", false);
        this.backgroundSetting = new BooleanSetting("Background", true);
        this.preventCloseSetting = new BooleanSetting("Prevent Close", false);
        this.roundnessSetting = new NumberSetting("Roundness", 5.0, 0.0, 20.0, 1.0);
        this.animationsSetting = new ModeSetting("Animations", "Normal", new String[]{"Normal", "None", "Slide"});
        this.guiKeySetting = new NumberSetting("GUI Key", 341.0, 0.0, 400.0, 1.0);
        this.guiKeyRSetting = new NumberSetting("GUI Key R", 342.0, 0.0, 400.0, 1.0);

        ColorTheme.instance = this;

        this.addSetting(this.redSetting);
        this.addSetting(this.greenSetting);
        this.addSetting(this.blueSetting);
        this.addSetting(this.opacitySetting);
        this.addSetting(this.breathingSetting);
        this.addSetting(this.rainbowSetting);
        this.addSetting(this.backgroundSetting);
        this.addSetting(this.preventCloseSetting);
        this.addSetting(this.roundnessSetting);
        this.addSetting(this.animationsSetting);
        this.addSetting(this.guiKeySetting);
        this.addSetting(this.guiKeyRSetting);
    }

    public static ColorTheme getInstance() {
        return ColorTheme.instance;
    }

    public int getColor(float timeOffset) {
        int r = (int) this.redSetting.getValue();
        int g = (int) this.greenSetting.getValue();
        int b = (int) this.blueSetting.getValue();
        int a = (int) this.opacitySetting.getValue();

        if (this.rainbowSetting.getValue()) {
            int rgb = Color.HSBtoRGB((float) (System.currentTimeMillis() % 3600L) / 3600.0f, 0.8f, 1.0f);
            r = (rgb >> 16) & 255;
            g = (rgb >> 8) & 255;
            b = rgb & 255;
        }

        if (this.breathingSetting.getValue()) {
            a = (int) ((float) a * (0.6f + 0.4f * (float) (Math.sin((double) timeOffset * 3.0) * 0.5 + 0.5)));
        }

        return (a << 24) | ((r & 255) << 16) | ((g & 255) << 8) | (b & 255);
    }

    public int getThemeColor() {
        return this.getColor((float) System.currentTimeMillis() / 1000.0f);
    }
}
