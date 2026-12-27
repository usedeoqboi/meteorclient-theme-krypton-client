package dev.boxtheme;

import java.lang.reflect.Field;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.themes.meteor.MeteorGuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WWindow;
import meteordevelopment.meteorclient.gui.widgets.input.WSlider;
import meteordevelopment.meteorclient.gui.widgets.pressable.WCheckbox;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;

public class BoxTheme extends MeteorGuiTheme {
    final Style style;

    public BoxTheme(Style style) {
        super();
        this.style = style;
        rename(style.name());
        SettingColor accent = new SettingColor(style.accent().r, style.accent().g, style.accent().b);
        accentColor.set(accent);
        checkboxColor.set(accent);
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
        return w(new BoxWindow(icon, style.caps() ? title.toUpperCase() : title, style));
    }

    @Override
    public WWidget module(Module module, String title) {
        return w(new BoxModule(module, title, style));
    }

    @Override
    public WCheckbox checkbox(boolean checked) {
        return w(new BoxToggle(checked, style));
    }

    @Override
    public WSlider slider(double value, double min, double max) {
        return w(new BoxSlider(value, min, max, style));
    }
}
