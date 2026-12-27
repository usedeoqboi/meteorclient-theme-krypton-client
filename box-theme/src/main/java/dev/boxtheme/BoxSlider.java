package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.input.WMeteorSlider;

public class BoxSlider extends WMeteorSlider {
    public BoxSlider(double value, double min, double max) {
        super(value, min, max);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double size = handleSize();
        double progress = max > min ? Math.clamp((value - min) / (max - min), 0, 1) : 0;
        double filled = (width - size) * progress;
        double line = theme.scale(3);
        double top = y + (height - line) / 2;

        renderer.quad(x + size / 2, top, width - size, line, BoxTheme.TRACK);
        renderer.quad(x + size / 2, top, filled, line, BoxTheme.ACCENT);
        BoxTheme.circle(renderer, x + filled, y + (height - size) / 2, size, BoxTheme.ACCENT);
    }
}
