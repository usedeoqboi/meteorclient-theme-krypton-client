package dev.boxtheme;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.widgets.pressable.WMeteorCheckbox;

public class BoxToggle extends WMeteorCheckbox {
    public BoxToggle(boolean checked) {
        super(checked);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double h = height * 0.7;
        BoxTheme.pill(renderer, x, y + (height - h) / 2, width, h, checked);
    }
}
