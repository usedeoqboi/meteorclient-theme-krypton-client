package dev.boxtheme;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.gui.GuiThemes;

public class BoxAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        GuiThemes.add(new BoxTheme());
    }

    @Override
    public String getPackage() {
        return "dev.boxtheme";
    }
}
