package com.chikmet.client.util;

import java.awt.Color;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class FontRenderUtil {
    public FontRenderUtil() {
        super();
    }

    public static void d1c948a3a(DrawContext context, TextRenderer textRenderer, String text, float x, float y, int color) {
        Color c = new Color(color, true);
        int shadowColor = new Color(c.getRed(), 0, 0, 70).getRGB();
        context.drawText(textRenderer, text, (int) x + 1, (int) y + 1, shadowColor, false);
        context.drawText(textRenderer, text, (int) x, (int) y, color, false);
    }
}
