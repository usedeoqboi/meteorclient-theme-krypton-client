package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WWindow;

public class BoxWindow extends WWindow {
    private final Style style;

    public BoxWindow(WWidget icon, String title, Style style) {
        super(icon, title);
        this.style = style;
    }

    @Override
    protected WHeader header(WWidget icon) {
        return new Header(icon);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        if (expanded || animProgress > 0) {
            Draw.round(renderer, x, y + header.height, width, height - header.height,
                theme.scale(style.radius()), style.body(), false, true);
        }
    }

    private class Header extends WHeader {
        Header(WWidget icon) {
            super(icon);
        }

        @Override
        protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
            boolean open = expanded || animProgress > 0;
            Draw.round(renderer, x, y, width, height, theme.scale(style.radius()), style.header(), true, !open);
            double line = theme.scale(2);
            double bar = width * 0.35;
            double sweep = (Math.sin(Draw.time() * 1.8 + x * 0.01) + 1) / 2;
            renderer.quad(x, y + height - line, width, line, Draw.alpha(Draw.accent(style, x), 0.35));
            renderer.quad(x + (width - bar) * sweep, y + height - line, bar, line, Draw.accent(style, x));
        }
    }
}
