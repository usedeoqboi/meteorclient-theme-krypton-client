package dev.boxtheme;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.gui.GuiThemes;

public class BoxAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        for (Style style : Style.ALL) GuiThemes.add(new BoxTheme(style));
    }

    @Override
    public String getPackage() {
        return "dev.boxtheme";
    }
}
