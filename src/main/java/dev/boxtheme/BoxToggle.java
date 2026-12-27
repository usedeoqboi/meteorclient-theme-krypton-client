package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.pressable.WMeteorCheckbox;

public class BoxToggle extends WMeteorCheckbox {
    private final Style style;
    private double on = -1;

    public BoxToggle(boolean checked, Style style) {
        super(checked);
        this.style = style;
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        on = Draw.ease(on, checked ? 1 : 0, delta);
        double h = height * 0.7;
        Draw.toggle(renderer, x, y + (height - h) / 2, width, h, on, Draw.accent(style, y));
    }
}
