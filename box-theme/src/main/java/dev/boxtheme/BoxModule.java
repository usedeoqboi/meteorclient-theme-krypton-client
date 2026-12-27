package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.WMeteorModule;
import meteordevelopment.meteorclient.systems.modules.Module;

public class BoxModule extends WMeteorModule {
    private final Module mod;
    private final String label;

    public BoxModule(Module module, String title) {
        super(module, title);
        mod = module;
        label = title.toUpperCase();
    }

    @Override
    protected void onCalculateSize() {
        double pad = pad();
        width = pad * 3 + theme.textWidth(label) + theme.textHeight() * 1.5;
        height = pad + theme.textHeight() + pad;
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double pad = pad();
        double th = theme.textHeight();
        boolean on = mod.isActive();

        if (mouseOver) renderer.quad(this, BoxTheme.ROW);
        if (on) renderer.quad(x, y, theme.scale(3), height, BoxTheme.ACCENT);

        renderer.text(label, x + pad + theme.scale(3), y + pad, theme.textColor(), false);

        double w = th * 1.4;
        double h = th * 0.75;
        BoxTheme.pill(renderer, x + width - pad - w, y + (height - h) / 2, w, h, on);
    }
}
