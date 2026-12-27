package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.input.WMeteorSlider;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class BoxSlider extends WMeteorSlider {
    private final Style style;
    private double shown = -1;
    private double hover = -1;

    public BoxSlider(double value, double min, double max, Style style) {
        super(value, min, max);
        this.style = style;
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double size = handleSize();
        double progress = max > min ? Math.clamp((value - min) / (max - min), 0, 1) : 0;
        shown = Draw.ease(shown, progress, delta);
        hover = Draw.ease(hover, mouseOver ? 1 : 0, delta);

        double filled = (width - size) * shown;
        double line = theme.scale(4);
        double top = y + (height - line) / 2;
        double knob = size * (0.8 + 0.2 * hover);
        Color accent = Draw.accent(style, y);

        Draw.round(renderer, x + size / 2, top, width - size, line, line / 2, style.hover());
        Draw.round(renderer, x + size / 2, top, filled, line, line / 2, accent);
        double halo = knob * (1 + 0.6 * hover);
        renderer.quad(x + filled + (size - halo) / 2, y + (height - halo) / 2, halo, halo, GuiRenderer.CIRCLE, Draw.alpha(accent, 0.25 * hover));
        renderer.quad(x + filled + (size - knob) / 2, y + (height - knob) / 2, knob, knob, GuiRenderer.CIRCLE, accent);
    }
}
