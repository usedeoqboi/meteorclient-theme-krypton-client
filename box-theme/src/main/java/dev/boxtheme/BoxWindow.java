package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WWindow;

public class BoxWindow extends WWindow {
    public BoxWindow(WWidget icon, String title) {
        super(icon, title);
    }

    @Override
    protected WHeader header(WWidget icon) {
        return new Header(icon);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        if (expanded || animProgress > 0) {
            renderer.quad(x, y + header.height, width, height - header.height, BoxTheme.BODY);
        }
    }

    private class Header extends WHeader {
        Header(WWidget icon) {
            super(icon);
        }

        @Override
        public void init() {
            add(theme.label(title.toUpperCase(), true)).expandCellX().center().pad(4);
        }

        @Override
        protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
            renderer.quad(this, BoxTheme.HEADER);
        }
    }
}
