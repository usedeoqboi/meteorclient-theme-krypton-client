package dev.boxtheme;

import java.lang.reflect.Field;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.meteor.MeteorGuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WWindow;
import meteordevelopment.meteorclient.gui.widgets.input.WSlider;
import meteordevelopment.meteorclient.gui.widgets.pressable.WCheckbox;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;

public class BoxTheme extends MeteorGuiTheme {
    static final Color BODY = new Color(19, 21, 27, 240);
    static final Color HEADER = new Color(25, 28, 36, 250);
    static final Color ROW = new Color(36, 40, 52, 220);
    static final Color ACCENT = new Color(92, 170, 255, 255);
    static final Color TRACK = new Color(55, 59, 70, 255);
    static final Color KNOB = new Color(150, 155, 168, 255);
    static final Color WHITE = new Color(235, 238, 245, 255);

    public BoxTheme() {
        super();
        rename("Box");
        accentColor.set(new SettingColor(92, 170, 255));
        checkboxColor.set(new SettingColor(92, 170, 255));
        textColor.set(new SettingColor(225, 228, 236));
        titleTextColor.set(new SettingColor(255, 255, 255));
    }

    // The parent names itself "Meteor", which would replace the stock theme.
    private void rename(String value) {
        try {
            Field field = GuiTheme.class.getDeclaredField("name");
            field.setAccessible(true);
            field.set(this, value);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not rename theme", e);
        }
    }

    @Override
    public WWindow window(WWidget icon, String title) {
        return w(new BoxWindow(icon, title));
    }

    @Override
    public WWidget module(Module module, String title) {
        return w(new BoxModule(module, title));
    }

    @Override
    public WCheckbox checkbox(boolean checked) {
        return w(new BoxToggle(checked));
    }

    @Override
    public WSlider slider(double value, double min, double max) {
        return w(new BoxSlider(value, min, max));
    }

    static void circle(GuiRenderer r, double x, double y, double d, Color c) {
        r.quad(x, y, d, d, GuiRenderer.CIRCLE, c);
    }

    static void pill(GuiRenderer r, double x, double y, double w, double h, boolean on) {
        Color track = on ? ACCENT : TRACK;
        circle(r, x, y, h, track);
        circle(r, x + w - h, y, h, track);
        r.quad(x + h / 2, y, w - h, h, track);
        double inset = h * 0.12;
        double d = h - inset * 2;
        circle(r, on ? x + w - d - inset : x + inset, y + inset, d, on ? WHITE : KNOB);
    }
}
