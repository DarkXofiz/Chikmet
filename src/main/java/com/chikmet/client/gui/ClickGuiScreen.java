package com.chikmet.client.gui;

import com.chikmet.client.ChikmetClient;
import com.chikmet.client.module.ColorTheme;
import com.chikmet.client.module.Module;
import com.chikmet.client.setting.BooleanSetting;
import com.chikmet.client.setting.ModeSetting;
import com.chikmet.client.setting.NumberSetting;
import com.chikmet.client.setting.Setting;
import com.chikmet.client.util.AnimationUtil;
import com.chikmet.client.util.FontRenderUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGuiScreen extends Screen {
    private final List<Panel> panels = new ArrayList<>();
    private long openTime;
    public NumberSetting activeSlider;
    public int bindingThemeKey; // 0 = none, 1 = binding primary, 2 = binding secondary
    private AnimationUtil animUtil;
    private boolean particlesInitialized;
    private final float[] particleX = new float[60];
    private final float[] particleY = new float[60];
    private final float[] particleSpeed = new float[60];
    private final float[] particleSize = new float[60];
    private final float[] particleDrift = new float[60];

    public ClickGuiScreen() {
        super(Text.literal("cberkacık full version"));
    }

    private ColorTheme getTheme() {
        return ColorTheme.getInstance();
    }

    private boolean hasTheme() {
        return getTheme() != null;
    }

    public int getThemeColor() {
        if (hasTheme()) {
            return getTheme().getThemeColor();
        }
        return -12549889;
    }

    public int getRoundness() {
        if (hasTheme()) {
            return (int) getTheme().roundnessSetting.getValue();
        }
        return 8;
    }

    @Override
    protected void init() {
        this.openTime = System.currentTimeMillis();
        this.animUtil = new AnimationUtil();
        this.panels.clear();
        List<Module.Kind> kinds = new ArrayList<>();
        for (Module.Kind kind : Module.Kind.values()) {
            if (ChikmetClient.INSTANCE.j26b605c4.d549c7de3(kind).isEmpty()) continue;
            kinds.add(kind);
        }
        int startX = this.width / 2 - (kinds.size() * 100 + (kinds.size() - 1) * 20) / 2;
        for (Module.Kind kind : kinds) {
            this.panels.add(new Panel(this, kind, startX, 50));
            startX += 120;
        }
        this.particlesInitialized = false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        float elapsed = (float) (System.currentTimeMillis() - this.openTime) / 1000.0f / 0.4f;
        float progress = 1.0f - (float) Math.pow(1.0f - Math.min(1.0f, elapsed), 3.0);
        String anim = hasTheme() ? getTheme().animationsSetting.getMode() : "Normal";
        if (hasTheme() && getTheme().backgroundSetting.getValue()) {
            context.fill(0, 0, this.width, this.height, ((int) (150.0f * progress) << 24));
        }
        if (anim.equals("None")) {
            progress = 1.0f;
        }
        this.renderParticles(context, delta);
        if (this.animUtil != null) {
            this.animUtil.update();
        }
        String title = "cberkacık full version";
        FontRenderUtil.d1c948a3a(context, this.textRenderer, title, (float) (this.width - this.textRenderer.getWidth(title)) / 2.0f, 15.0f, this.getThemeColor());
        FontRenderUtil.d1c948a3a(context, this.textRenderer, title, (float) (this.width - this.textRenderer.getWidth(title)) / 2.0f, (float) this.height - 20.0f, -1);

        for (Panel panel : this.panels) {
            panel.render(context, mouseX, mouseY, delta, progress);
        }
        if (this.activeSlider != null) {
            this.updateActiveSlider(mouseX);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    private void updateActiveSlider(int mouseX) {
        for (Panel panel : this.panels) {
            for (Tab tab : panel.tabs) {
                if (!tab.expanded) continue;
                tab.updateSlider(mouseX, this.activeSlider);
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.bindingThemeKey > 0) {
            ColorTheme theme = ColorTheme.getInstance();
            if (theme != null) {
                int key = -(button + 1000);
                if (this.bindingThemeKey == 1) {
                    this.bindingThemeKey = 2;
                    theme.guiKeySetting.setValue(key);
                } else {
                    this.bindingThemeKey = 0;
                    theme.guiKeyRSetting.setValue(key);
                }
            }
            return true;
        }
        for (Panel panel : this.panels) {
            for (Tab tab : panel.tabs) {
                if (tab.bindingKey) {
                    tab.module.setKey(-(button + 1000));
                    tab.bindingKey = false;
                    return true;
                }
            }
        }
        for (Panel panel : this.panels) {
            panel.mouseClicked(mouseX, mouseY, button);
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.activeSlider = null;
        for (Panel panel : this.panels) {
            panel.mouseReleased();
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.bindingThemeKey > 0) {
            ColorTheme theme = ColorTheme.getInstance();
            if (theme != null) {
                if (this.bindingThemeKey == 1) {
                    if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE) {
                        this.bindingThemeKey = 0;
                    } else {
                        this.bindingThemeKey = 2;
                        theme.guiKeySetting.setValue((double) keyCode);
                    }
                } else if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE) {
                    this.bindingThemeKey = 0;
                    theme.guiKeyRSetting.setValue(0.0);
                } else {
                    this.bindingThemeKey = 0;
                    theme.guiKeyRSetting.setValue((double) keyCode);
                }
            }
            return true;
        }
        for (Panel panel : this.panels) {
            for (Tab tab : panel.tabs) {
                if (!tab.bindingKey) continue;
                if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE) {
                    tab.module.setKey(0);
                } else {
                    tab.module.setKey(keyCode);
                }
                tab.bindingKey = false;
                return true;
            }
        }
        if (hasTheme() && getTheme().preventCloseSetting.getValue() && keyCode == GLFW.GLFW_KEY_ESCAPE) {
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void tick() {
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private void renderParticles(DrawContext context, float delta) {
        int w = this.width;
        int h = this.height;
        if (!this.particlesInitialized || w == 0) {
            for (int i = 0; i < 60; ++i) {
                this.particleX[i] = (float) (Math.random() * (double) w);
                this.particleY[i] = (float) (Math.random() * (double) h);
                this.particleSpeed[i] = (float) (0.4 + Math.random() * 0.8);
                this.particleSize[i] = (float) (1.0 + Math.random() * 2.0);
                this.particleDrift[i] = (float) ((Math.random() - 0.5) * 0.3);
            }
            this.particlesInitialized = true;
        }
        for (int i = 0; i < 60; ++i) {
            this.particleY[i] += this.particleSpeed[i];
            this.particleX[i] += this.particleDrift[i];
            if (this.particleY[i] > (float) (h + 4)) {
                this.particleY[i] = -4.0f;
                this.particleX[i] = (float) (Math.random() * (double) w);
                this.particleSpeed[i] = (float) (0.4 + Math.random() * 0.8);
                this.particleSize[i] = (float) (1.0 + Math.random() * 2.0);
                this.particleDrift[i] = (float) ((Math.random() - 0.5) * 0.3);
            }
            int alpha = (int) (140.0f + 115.0f * (this.particleSize[i] - 1.0f) / 2.0f) & 255;
            int color = (alpha << 24) | 0xDDEEFF;
            int s = (int) this.particleSize[i];
            context.fill((int) this.particleX[i], (int) this.particleY[i], (int) this.particleX[i] + s, (int) this.particleY[i] + s, color);
        }
    }

    public static int applyAlpha(int color, int alpha) {
        return (color & 0xFFFFFF) | ((alpha & 255) << 24);
    }

    public static void drawRoundedRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + radius, y + height - radius, color);
        context.fill(x + width - radius, y + radius, x + width, y + height - radius, color);
        context.fill(x, y, x + radius, y + radius, color);
        context.fill(x + width - radius, y, x + width, y + radius, color);
        context.fill(x, y + height - radius, x + radius, y + height, color);
        context.fill(x + width - radius, y + height - radius, x + width, y + height, color);
    }

    public static String getKeyName(int keyCode) {
        if (keyCode < 0) {
            return "MB" + (-keyCode - 1000);
        }
        if (keyCode == 0) {
            return "None";
        }
        String name = GLFW.glfwGetKeyName(keyCode, 0);
        if (name != null) {
            return name.toUpperCase(Locale.ROOT);
        }
        if (keyCode >= 290 && keyCode <= 314) {
            return "F" + (keyCode - 289);
        }
        if (keyCode == 256) return "ESC";
        if (keyCode == 257) return "ENTER";
        if (keyCode == 258) return "TAB";
        if (keyCode == 32) return "SPACE";
        if (keyCode == 265) return "UP";
        if (keyCode == 264) return "DOWN";
        if (keyCode == 263) return "LEFT";
        if (keyCode == 262) return "RIGHT";
        if (keyCode == 341 || keyCode == 345) return "CTRL";
        if (keyCode == 340 || keyCode == 344) return "SHIFT";
        if (keyCode == 342 || keyCode == 346) return "ALT";
        return "K" + keyCode;
    }

    static class Panel {
        final Module.Kind kind;
        int x;
        int y;
        private int dragX;
        private int dragY;
        private float prevX;
        final List<Tab> tabs = new ArrayList<>();
        private boolean open = true;
        private boolean dragging = false;
        private float animOffset = 0.0f;
        final ClickGuiScreen screen;

        Panel(ClickGuiScreen screen, Module.Kind kind, int x, int y) {
            this.screen = screen;
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.prevX = x;
            for (Module m : ChikmetClient.INSTANCE.j26b605c4.d549c7de3(kind)) {
                this.tabs.add(new Tab(screen, this, m));
            }
        }

        void render(DrawContext context, int mouseX, int mouseY, float delta, float anim) {
            if (this.dragging) {
                this.x = mouseX - this.dragX;
                this.y = mouseY - this.dragY;
                this.animOffset += (((float) this.x - this.prevX) * 2.5f - this.animOffset) * 0.12f;
            } else {
                this.animOffset += (0.0f - this.animOffset) * 0.15f;
            }
            this.prevX = this.x;
            int height = this.getHeight();
            int roundness = this.screen.getRoundness();
            int alpha = (int) (245.0f * anim);
            ClickGuiScreen.drawRoundedRect(context, this.x, this.y, 112, height, roundness, ClickGuiScreen.applyAlpha(-183496688, alpha));
            ClickGuiScreen.drawRoundedRect(context, this.x, this.y, 112, 18, roundness, ClickGuiScreen.applyAlpha(-182838758, alpha));
            context.fill(this.x + 10, this.y + 16, this.x + 102, this.y + 17, ClickGuiScreen.applyAlpha(this.screen.getThemeColor(), alpha));
            String title = this.kind.getDisplayName();
            context.drawText(this.screen.textRenderer, title, this.x + (112 - this.screen.textRenderer.getWidth(title)) / 2, this.y + 5, ClickGuiScreen.applyAlpha(-1, alpha), false);
            if (this.open) {
                int tabY = this.y + 18;
                for (Tab tab : this.tabs) {
                    tab.render(context, this.x, tabY, 112, mouseX, mouseY, anim);
                    tabY += tab.height;
                }
            }
        }

        int getHeight() {
            if (!this.open) {
                return 18;
            }
            int h = 18;
            for (Tab tab : this.tabs) {
                h += tab.height;
            }
            return h;
        }

        void mouseClicked(double mouseX, double mouseY, int button) {
            if (mouseX >= (double) this.x && mouseX <= (double) (this.x + 112) && mouseY >= (double) this.y && mouseY <= (double) (this.y + 18)) {
                if (button == 0) {
                    this.dragging = true;
                    this.dragX = (int) (mouseX - (double) this.x);
                    this.dragY = (int) (mouseY - (double) this.y);
                } else if (button == 1) {
                    this.open = !this.open;
                }
                return;
            }
            if (this.open) {
                int tabY = this.y + 18;
                for (Tab tab : this.tabs) {
                    tab.mouseClicked(mouseX, mouseY, button, this.x, tabY, 112);
                    tabY += tab.height;
                }
            }
        }

        void mouseReleased() {
            this.dragging = false;
        }
    }

    static class Tab {
        final Module module;
        final Panel panel;
        boolean expanded = false;
        boolean bindingKey = false;
        int height = 15;
        private float enabledAnim = 0.0f;
        private float expandAnim = 0.0f;
        final ClickGuiScreen screen;

        Tab(ClickGuiScreen screen, Panel panel, Module module) {
            this.screen = screen;
            this.panel = panel;
            this.module = module;
        }

        void render(DrawContext context, int x, int y, int width, int mouseX, int mouseY, float anim) {
            this.enabledAnim += ((this.module.isEnabled() ? 1.0f : 0.0f) - this.enabledAnim) * 0.18f;
            this.expandAnim += ((this.expanded ? 1.0f : 0.0f) - this.expandAnim) * 0.18f;
            int alpha = (int) (245.0f * anim);
            boolean hovered = mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + 15;
            context.fill(x, y, x + width, y + 15, ClickGuiScreen.applyAlpha(hovered ? -181062347 : -182115035, alpha));
            if (this.enabledAnim > 0.01f) {
                context.fill(x, y, x + 2, y + 15, ClickGuiScreen.applyAlpha(this.screen.getThemeColor(), (int) (255.0f * this.enabledAnim * anim)));
            }
            String title = this.module.getName();
            if (this.bindingKey) {
                title = "[...]";
            } else if (this.module.getKey() != 0) {
                int key = this.module.getKey();
                title = key > 0 ? title + " [" + ClickGuiScreen.getKeyName(key) + "]" : title + " [MB" + (-key - 1000) + "]";
            }
            context.drawText(this.screen.textRenderer, title, x + 7, y + 4, ClickGuiScreen.applyAlpha(-1, alpha), false);

            if (this.expandAnim > 0.01f) {
                int currY = y + 15;
                int expandAlpha = (int) (255.0f * this.expandAnim * anim);
                boolean keyHovered = mouseX >= x && mouseX <= x + width && mouseY >= currY && mouseY <= currY + 14;
                context.fill(x, currY, x + width, currY + 14, ClickGuiScreen.applyAlpha(keyHovered ? -181062347 : -182115035, expandAlpha));
                String keyText = this.bindingKey ? "Key: ..." : "Key: " + ClickGuiScreen.getKeyName(this.module.getKey());
                context.drawText(this.screen.textRenderer, keyText, x + 7, currY + 3, ClickGuiScreen.applyAlpha(-1, expandAlpha), false);

                int themeOffset = (this.module == ColorTheme.getInstance()) ? 14 : 0;
                if (themeOffset > 0) {
                    int menuY = currY + 14;
                    boolean menuHovered = mouseX >= x && mouseX <= x + width && mouseY >= menuY && mouseY <= menuY + 14;
                    context.fill(x, menuY, x + width, menuY + 14, ClickGuiScreen.applyAlpha(menuHovered ? -181062347 : -182115035, expandAlpha));
                    String menuKeyStr;
                    if (this.screen.bindingThemeKey == 1) {
                        menuKeyStr = "...";
                    } else {
                        String primary = ClickGuiScreen.getKeyName((int) ColorTheme.getInstance().guiKeySetting.getValue());
                        int secondary = (int) ColorTheme.getInstance().guiKeyRSetting.getValue();
                        menuKeyStr = this.screen.bindingThemeKey == 2 ? primary + " + ..." : (secondary == 0 ? primary : primary + " + " + ClickGuiScreen.getKeyName(secondary));
                    }
                    context.drawText(this.screen.textRenderer, "Menu:  " + menuKeyStr, x + 7, menuY + 3, ClickGuiScreen.applyAlpha(-1, expandAlpha), false);
                }

                currY = currY + 14 + themeOffset;
                for (Setting setting : this.module.getSettings()) {
                    if (this.isIgnoredSetting(setting)) continue;
                    if (setting instanceof BooleanSetting) {
                        this.renderBoolean(context, (BooleanSetting) setting, x, currY, width, expandAlpha, mouseX, mouseY);
                        currY += 14;
                    } else if (setting instanceof NumberSetting) {
                        this.renderNumber(context, (NumberSetting) setting, x, currY, width, expandAlpha, mouseX, mouseY);
                        currY += 19;
                    } else if (setting instanceof ModeSetting) {
                        this.renderMode(context, (ModeSetting) setting, x, currY, width, expandAlpha, mouseX, mouseY);
                        currY += 14;
                    }
                }
            }

            int targetH = 15;
            if (this.expanded) {
                targetH = 29 + (this.module == ColorTheme.getInstance() ? 14 : 0);
                for (Setting s : this.module.getSettings()) {
                    if (this.isIgnoredSetting(s)) continue;
                    targetH += (s instanceof NumberSetting) ? 19 : 14;
                }
            }
            this.height = (int) (15.0f + (float) (targetH - 15) * this.expandAnim);
        }

        private boolean isIgnoredSetting(Setting s) {
            ColorTheme theme = ColorTheme.getInstance();
            return theme != null && (s == theme.guiKeySetting || s == theme.guiKeyRSetting);
        }

        private void renderNumber(DrawContext context, NumberSetting setting, int x, int y, int width, int alpha, int mouseX, int mouseY) {
            double val = setting.getValue();
            String valStr = (val == Math.floor(val)) ? String.valueOf((int) val) : String.format(Locale.ROOT, "%.1f", val);
            context.drawText(this.screen.textRenderer, setting.getName() + ": " + valStr, x + 7, y + 3, ClickGuiScreen.applyAlpha(-1, alpha), false);
            double ratio = Math.max(0.0, Math.min(1.0, (setting.getValue() - setting.getMin()) / (setting.getMax() - setting.getMin())));
            context.fill(x + 7, y + 14, x + width - 7, y + 15, ClickGuiScreen.applyAlpha(-16777216, alpha));
            context.fill(x + 7, y + 14, x + 7 + (int) ((double) (width - 14) * ratio), y + 15, ClickGuiScreen.applyAlpha(this.screen.getThemeColor(), alpha));
        }

        private void renderBoolean(DrawContext context, BooleanSetting setting, int x, int y, int width, int alpha, int mouseX, int mouseY) {
            context.fill(x + 4, y + 4, x + 10, y + 10, ClickGuiScreen.applyAlpha(setting.getValue() ? this.screen.getThemeColor() : -16777216, alpha));
            context.drawText(this.screen.textRenderer, setting.getName(), x + 15, y + 3, ClickGuiScreen.applyAlpha(setting.getValue() ? -1 : -5592406, alpha), false);
        }

        private void renderMode(DrawContext context, ModeSetting setting, int x, int y, int width, int alpha, int mouseX, int mouseY) {
            context.drawText(this.screen.textRenderer, setting.getName() + " > " + setting.getMode(), x + 7, y + 3, ClickGuiScreen.applyAlpha(-1, alpha), false);
        }

        void mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width) {
            if (mouseX >= (double) x && mouseX <= (double) (x + width) && mouseY >= (double) y && mouseY <= (double) (y + 15)) {
                if (button == 0) {
                    this.module.toggle();
                } else if (button == 1) {
                    this.expanded = !this.expanded;
                } else if (button == 2) {
                    this.bindingKey = !this.bindingKey;
                }
                return;
            }
            if (this.expanded) {
                int currY = y + 15;
                if (mouseX >= (double) x && mouseX <= (double) (x + width) && mouseY >= (double) currY && mouseY <= (double) (currY + 14)) {
                    this.bindingKey = !this.bindingKey;
                    return;
                }
                int themeOffset = (this.module == ColorTheme.getInstance()) ? 14 : 0;
                if (themeOffset > 0 && mouseX >= (double) x && mouseX <= (double) (x + width) && mouseY >= (double) (currY + 14) && mouseY <= (double) (currY + 28)) {
                    this.screen.bindingThemeKey = (this.screen.bindingThemeKey > 0) ? 0 : 1;
                    return;
                }
                currY = currY + 14 + themeOffset;
                for (Setting s : this.module.getSettings()) {
                    if (this.isIgnoredSetting(s)) continue;
                    int itemH = (s instanceof NumberSetting) ? 19 : 14;
                    if (mouseX >= (double) x && mouseX <= (double) (x + width) && mouseY >= (double) currY && mouseY <= (double) (currY + itemH)) {
                        if (s instanceof BooleanSetting) {
                            BooleanSetting bs = (BooleanSetting) s;
                            bs.setValue(!bs.getValue());
                        } else if (s instanceof NumberSetting) {
                            this.screen.activeSlider = (NumberSetting) s;
                        } else if (s instanceof ModeSetting) {
                            ((ModeSetting) s).cycle();
                        }
                        return;
                    }
                    currY += itemH;
                }
            }
        }

        void updateSlider(double mouseX, NumberSetting setting) {
            double ratio = Math.max(0.0, Math.min(1.0, (mouseX - (double) (this.panel.x + 7)) / 98.0));
            double rawVal = setting.getMin() + ratio * (setting.getMax() - setting.getMin());
            double rounded = (double) Math.round(rawVal * 10.0) / 10.0;
            setting.setValue(rounded);
        }
    }
}
