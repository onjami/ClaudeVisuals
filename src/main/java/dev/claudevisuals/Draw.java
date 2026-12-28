package dev.claudevisuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Всё рисуется в настоящих пикселях экрана, поэтому края и текст гладкие. */
public final class Draw {
    public static void rect(DrawContext c, int x, int y, int w, int h, int r, int color) {
        r = Math.min(r, Math.min(w, h) / 2);
        c.fill(x, y + r, x + w, y + h - r, color);
        int a = color >>> 24;
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            double inset = r - Math.sqrt(r * r - dy * dy);
            int full = (int) Math.ceil(inset);
            int edge = ((int) (a * (full - inset)) << 24) | (color & 0xFFFFFF);
            for (int row : new int[]{y + i, y + h - 1 - i}) {
                c.fill(x + full, row, x + w - full, row + 1, color);
                if (full > 0 && (edge >>> 24) > 0) {
                    c.fill(x + full - 1, row, x + full, row + 1, edge);
                    c.fill(x + w - full, row, x + w - full + 1, row + 1, edge);
                }
            }
        }
    }

    public static void circle(DrawContext c, int cx, int cy, int r, int color) {
        rect(c, cx - r, cy - r, r * 2, r * 2, r, color);
    }

    /** size: 18, 26, 40 или 140 (для экрана 1080p); u — масштаб под разрешение. */
    public static void text(DrawContext c, String s, int cx, int cy, int size, float u, int color) {
        var font = MinecraftClient.getInstance().textRenderer;
        Text t = Text.literal(s).setStyle(Style.EMPTY.withFont(
                new StyleSpriteSource.Font(Identifier.of("claudevisuals", "s" + size))));
        var m = c.getMatrices();
        m.pushMatrix();
        m.translate(cx - font.getWidth(t) * u / 2f, cy + size * 0.36f * u);
        m.scale(u, u);
        c.drawText(font, t, 0, -7, color, false); // базовая линия шрифта на y+7
        m.popMatrix();
    }
}
