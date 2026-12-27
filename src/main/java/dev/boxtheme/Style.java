package dev.boxtheme;

import meteordevelopment.meteorclient.utils.render.color.Color;

public record Style(String name, Color body, Color header, Color hover, Color accent, int radius, Mode mode, boolean caps) {
    public enum Mode { PILL, FILL, TEXT, DOT }

    private static Color rgb(int r, int g, int b) {
        return new Color(r, g, b, 255);
    }

    public static final Style[] ALL = {
        new Style("Box", rgb(19, 21, 27), rgb(27, 30, 39), rgb(40, 45, 58), rgb(92, 170, 255), 7, Mode.PILL, true),
        new Style("Wurst", rgb(64, 64, 64), rgb(45, 45, 45), rgb(90, 90, 90), rgb(38, 166, 38), 3, Mode.FILL, false),
        new Style("LiquidBounce", rgb(18, 19, 22), rgb(10, 11, 13), rgb(34, 36, 42), rgb(70, 119, 255), 5, Mode.TEXT, false),
        new Style("Vape", rgb(26, 25, 26), rgb(34, 33, 34), rgb(46, 45, 46), rgb(5, 134, 105), 8, Mode.FILL, false),
        new Style("Rise", rgb(23, 25, 34), rgb(30, 32, 44), rgb(42, 45, 62), rgb(146, 112, 255), 12, Mode.DOT, false),
        new Style("Future", rgb(22, 18, 20), rgb(130, 28, 45), rgb(48, 34, 39), rgb(190, 45, 68), 2, Mode.FILL, false),
        new Style("Impact", rgb(20,22,26), rgb(30,33,40), rgb(42,46,56), rgb(0,170,255), 4, Mode.TEXT, false),
        new Style("Sigma", rgb(30,30,32), rgb(40,40,44), rgb(52,52,57), rgb(255,255,255), 10, Mode.DOT, false),
        new Style("Astolfo", rgb(24,24,24), rgb(32,32,32), rgb(44,44,44), rgb(255,120,200), 0, Mode.FILL, false),
        new Style("Novoline", rgb(21,21,25), rgb(29,29,35), rgb(40,40,48), rgb(130,90,255), 6, Mode.FILL, false),
        new Style("Tenacity", rgb(25,25,30), rgb(35,30,48), rgb(46,44,58), rgb(230,80,170), 10, Mode.PILL, false),
        new Style("Exhibition", rgb(17,17,17), rgb(30,30,30), rgb(38,38,38), rgb(120,200,50), 0, Mode.TEXT, false),
        new Style("Raven", rgb(26,26,28), rgb(20,20,22), rgb(44,44,48), rgb(80,220,200), 4, Mode.TEXT, false),
        new Style("Lambda", rgb(24,26,30), rgb(180,70,40), rgb(42,46,54), rgb(230,100,60), 5, Mode.FILL, false),
        new Style("KamiBlue", rgb(30,32,38), rgb(55,110,180), rgb(46,50,60), rgb(90,160,240), 3, Mode.FILL, false),
        new Style("RusherHack", rgb(16,18,20), rgb(28,32,36), rgb(36,40,46), rgb(50,200,120), 2, Mode.PILL, false),
        new Style("Salhack", rgb(20,20,28), rgb(70,50,150), rgb(38,36,54), rgb(150,110,255), 4, Mode.DOT, false),
        new Style("Phobos", rgb(22,16,28), rgb(90,40,120), rgb(46,32,56), rgb(180,90,230), 3, Mode.FILL, false),
        new Style("Konas", rgb(18,20,24), rgb(24,28,34), rgb(38,42,50), rgb(255,170,60), 8, Mode.PILL, false),
        new Style("ThunderHack", rgb(14,16,24), rgb(24,28,44), rgb(30,36,56), rgb(90,190,255), 9, Mode.DOT, false),
        new Style("Inertia", rgb(28,28,30), rgb(38,38,42), rgb(50,50,56), rgb(240,80,80), 6, Mode.PILL, false),
        new Style("Aristois", rgb(18,22,22), rgb(24,44,44), rgb(34,50,50), rgb(40,210,190), 5, Mode.TEXT, false),
        new Style("Krypton", rgb(19,21,27), rgb(25,28,36), rgb(38,43,56), rgb(92,170,255), 4, Mode.PILL, true),
        new Style("Argon", rgb(16,14,22), rgb(30,22,44), rgb(40,32,58), rgb(170,90,255), 8, Mode.FILL, false),
        new Style("Prestige", rgb(18,18,20), rgb(26,24,18), rgb(42,38,28), rgb(235,190,70), 6, Mode.TEXT, false),
        new Style("Glazed", rgb(28,20,26), rgb(60,30,50), rgb(52,36,48), rgb(255,130,190), 11, Mode.PILL, false),
        new Style("Asteria", rgb(14,18,30), rgb(22,30,52), rgb(32,42,68), rgb(120,160,255), 9, Mode.DOT, false),
        new Style("Rainbow", rgb(18, 18, 22), rgb(28, 28, 34), rgb(42, 42, 52), rgb(255, 80, 80), 8, Mode.PILL, false),
        new Style("Chroma", rgb(14, 14, 16), rgb(22, 22, 26), rgb(36, 36, 42), rgb(255, 80, 80), 10, Mode.FILL, false)
    };
}
