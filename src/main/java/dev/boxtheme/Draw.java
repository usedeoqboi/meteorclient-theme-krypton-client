package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

final class Draw {
    static void round(GuiRenderer r, double x, double y, double w, double h, double radius, Color c, boolean top, boolean bottom) {
        int n = (int) Math.min(radius, Math.min(w, h) / 2);
        double start = y;
        double end = y + h;
        for (int i = 0; i < n; i++) {
            double d = n - i - 0.5;
            double inset = n - Math.sqrt(n * n - d * d);
            if (top) r.quad(x + inset, y + i, w - inset * 2, 1, c);
            if (bottom) r.quad(x + inset, y + h - i - 1, w - inset * 2, 1, c);
        }
        if (top) start += n;
        if (bottom) end -= n;
        if (end > start) r.quad(x, start, w, end - start, c);
    }

    static void round(GuiRenderer r, double x, double y, double w, double h, double radius, Color c) {
        round(r, x, y, w, h, radius, c, true, true);
    }

    static double time() {
        return (System.currentTimeMillis() % 3_600_000L) / 1000.0;
    }

    // Rainbow styles cycle their hue; offset staggers it down a window.
    static Color accent(Style s, double offset) {
        if (!s.rainbow()) return s.accent();
        int rgb = java.awt.Color.HSBtoRGB((float) ((time() * 0.15 + offset * 0.0015) % 1.0), 0.65f, 1f);
        return new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, 255);
    }

    static Color alpha(Color c, double a) {
        return new Color(c.r, c.g, c.b, (int) (255 * Math.clamp(a, 0, 1)));
    }

    static boolean light(Color c) {
        return c.r * 0.299 + c.g * 0.587 + c.b * 0.114 > 150;
    }

    static double ease(double current, double target, double delta) {
        if (current < 0) return target;
        return current + (target - current) * (1 - Math.exp(-delta * 14));
    }

    static Color mix(Color a, Color b, double t) {
        t = Math.clamp(t, 0, 1);
        return new Color(
            (int) (a.r + (b.r - a.r) * t),
            (int) (a.g + (b.g - a.g) * t),
            (int) (a.b + (b.b - a.b) * t),
            (int) (a.a + (b.a - a.a) * t));
    }

    static void toggle(GuiRenderer r, double x, double y, double w, double h, double t, Color accent) {
        round(r, x, y, w, h, h / 2, mix(new Color(70, 73, 84, 255), accent, t));
        double inset = h * 0.12;
        double d = h - inset * 2;
        double stretch = d * 0.45 * Math.sin(Math.PI * Math.clamp(t, 0, 1));
        double left = x + inset + (w - d - inset * 2 - stretch) * t;
        round(r, left, y + inset, d + stretch, d, d / 2, mix(new Color(240, 242, 248, 255), light(accent) ? new Color(30, 30, 40, 255) : new Color(240, 242, 248, 255), t));
    }
}
