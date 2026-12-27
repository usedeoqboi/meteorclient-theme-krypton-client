package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.WMeteorModule;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class BoxModule extends WMeteorModule {
    private final Module mod;
    private final String label;
    private final Style style;
    private double on = -1;
    private double hover = -1;
    private double flash = 0;
    private Boolean was;

    public BoxModule(Module module, String title, Style style) {
        super(module, title);
        this.mod = module;
        this.style = style;
        this.label = style.caps() ? title.toUpperCase() : title;
    }

    @Override
    protected void onCalculateSize() {
        double pad = pad();
        width = pad * 4 + theme.textWidth(label) + theme.textHeight() * 1.5;
        height = pad + theme.textHeight() + pad;
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        boolean active = mod.isActive();
        if (was != null && was != active) flash = 1;
        was = active;
        flash = Math.max(0, flash - delta * 2.5);
        on = Draw.ease(on, active ? 1 : 0, delta);
        Color accent = Draw.accent(style, y);
        hover = Draw.ease(hover, mouseOver ? 1 : 0, delta);

        double pad = pad();
        double th = theme.textHeight();
        double gap = theme.scale(2);
        double rad = theme.scale(style.radius());
        Color base = Draw.mix(style.body(), style.hover(), hover);
        if (style.mode() == Style.Mode.FILL) base = Draw.mix(base, accent, on * (0.85 + 0.15 * Math.sin(Draw.time() * 3 - y * 0.05)));
        Draw.round(renderer, x + gap, y + 1, width - gap * 2, height - 2, rad, base);

        if (flash > 0) {
            double grow = (width - gap * 2) * (1 - flash);
            Draw.round(renderer, x + (width - grow) / 2, y + 1, grow, height - 2, rad, Draw.alpha(accent, flash * 0.6));
        }

        double slide = theme.scale(4) * hover;
        Color text = theme.textColor();
        if (style.mode() == Style.Mode.TEXT) text = Draw.mix(text, accent, on);
        if (style.mode() == Style.Mode.FILL && Draw.light(accent)) text = Draw.mix(text, new Color(20, 20, 28, 255), on);
        renderer.text(label, x + pad + gap * 2 + slide, y + pad, text, false);

        if (style.mode() == Style.Mode.PILL) {
            double bar = (height - 6) * on;
            if (bar > 1) Draw.round(renderer, x + gap, y + (height - bar) / 2, theme.scale(3), bar, 2, accent);
            double w = th * 1.4;
            double h = th * 0.75;
            Draw.toggle(renderer, x + width - pad - gap - w, y + (height - h) / 2, w, h, on, accent);
        } else if (style.mode() == Style.Mode.DOT) {
            double d = th * 0.55 * on;
            if (d > 1) renderer.quad(x + width - pad - th * 0.3 - d / 2, y + (height - d) / 2, d, d, GuiRenderer.CIRCLE, accent);
        }
    }
}
