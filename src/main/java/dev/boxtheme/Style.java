package dev.boxtheme;

import meteordevelopment.meteorclient.utils.render.color.Color;

/** One theme's look. To add a theme, add one line to ALL. */
public record Style(String name, Color body, Color header, Color hover, Color accent, int radius, Mode mode, int flags) {
    public enum Mode { PILL, FILL, TEXT, DOT }

    private static final int CAPS = 1;
    private static final int RAINBOW = 2;

    public static final Style[] ALL = {
        // name, body, header, hover, accent, corner radius, module style, flags
        of("Box", 0x13151B, 0x1B1E27, 0x282D3A, 0x5CAAFF, 7, Mode.PILL, CAPS),
        of("Wurst", 0x404040, 0x2D2D2D, 0x5A5A5A, 0x26A626, 3, Mode.FILL, 0),
        of("LiquidBounce", 0x121316, 0x0A0B0D, 0x22242A, 0x4677FF, 5, Mode.TEXT, 0),
        of("Vape", 0x1A191A, 0x222122, 0x2E2D2E, 0x058669, 8, Mode.FILL, 0),
        of("Rise", 0x171922, 0x1E202C, 0x2A2D3E, 0x9270FF, 12, Mode.DOT, 0),
        of("Future", 0x161214, 0x821C2D, 0x302227, 0xBE2D44, 2, Mode.FILL, 0),
        of("Impact", 0x14161A, 0x1E2128, 0x2A2E38, 0x00AAFF, 4, Mode.TEXT, 0),
        of("Sigma", 0x1E1E20, 0x28282C, 0x343439, 0xFFFFFF, 10, Mode.DOT, 0),
        of("Astolfo", 0x181818, 0x202020, 0x2C2C2C, 0xFF78C8, 0, Mode.FILL, 0),
        of("Novoline", 0x151519, 0x1D1D23, 0x282830, 0x825AFF, 6, Mode.FILL, 0),
        of("Tenacity", 0x19191E, 0x231E30, 0x2E2C3A, 0xE650AA, 10, Mode.PILL, 0),
        of("Exhibition", 0x111111, 0x1E1E1E, 0x262626, 0x78C832, 0, Mode.TEXT, 0),
        of("Raven", 0x1A1A1C, 0x141416, 0x2C2C30, 0x50DCC8, 4, Mode.TEXT, 0),
        of("Lambda", 0x181A1E, 0xB44628, 0x2A2E36, 0xE6643C, 5, Mode.FILL, 0),
        of("KamiBlue", 0x1E2026, 0x376EB4, 0x2E323C, 0x5AA0F0, 3, Mode.FILL, 0),
        of("RusherHack", 0x101214, 0x1C2024, 0x24282E, 0x32C878, 2, Mode.PILL, 0),
        of("Salhack", 0x14141C, 0x463296, 0x262436, 0x966EFF, 4, Mode.DOT, 0),
        of("Phobos", 0x16101C, 0x5A2878, 0x2E2038, 0xB45AE6, 3, Mode.FILL, 0),
        of("Konas", 0x121418, 0x181C22, 0x262A32, 0xFFAA3C, 8, Mode.PILL, 0),
        of("ThunderHack", 0x0E1018, 0x181C2C, 0x1E2438, 0x5ABEFF, 9, Mode.DOT, 0),
        of("Inertia", 0x1C1C1E, 0x26262A, 0x323238, 0xF05050, 6, Mode.PILL, 0),
        of("Aristois", 0x121616, 0x182C2C, 0x223232, 0x28D2BE, 5, Mode.TEXT, 0),
        of("Krypton", 0x13151B, 0x191C24, 0x262B38, 0x5CAAFF, 4, Mode.PILL, CAPS),
        of("Argon", 0x100E16, 0x1E162C, 0x28203A, 0xAA5AFF, 8, Mode.FILL, 0),
        of("Prestige", 0x121214, 0x1A1812, 0x2A261C, 0xEBBE46, 6, Mode.TEXT, 0),
        of("Glazed", 0x1C141A, 0x3C1E32, 0x342430, 0xFF82BE, 11, Mode.PILL, 0),
        of("Asteria", 0x0E121E, 0x161E34, 0x202A44, 0x78A0FF, 9, Mode.DOT, 0),
        of("Catppuccin", 0x1E1E2E, 0x181825, 0x313244, 0xCBA6F7, 9, Mode.FILL, 0),
        of("Exeter", 0x141414, 0x781E1E, 0x282828, 0xC83232, 0, Mode.FILL, 0),
        of("MeteorRounded", 0x141414, 0x913DE2, 0x282828, 0x913DE2, 10, Mode.PILL, 0),
        of("THM", 0x0E0E14, 0x221830, 0x22222E, 0x78DCFF, 5, Mode.TEXT, 0),
        of("Nord", 0x2E3440, 0x3B4252, 0x434C5E, 0x88C0D0, 7, Mode.FILL, 0),
        of("Dracula", 0x282A36, 0x44475A, 0x3A3C4C, 0xBD93F9, 8, Mode.PILL, 0),
        of("Rainbow", 0x121216, 0x1C1C22, 0x2A2A34, 0xFF5050, 8, Mode.PILL, RAINBOW),
        of("Chroma", 0x0E0E10, 0x16161A, 0x24242A, 0xFF5050, 10, Mode.FILL, RAINBOW)
    };

    public boolean caps() {
        return (flags & CAPS) != 0;
    }

    public boolean rainbow() {
        return (flags & RAINBOW) != 0;
    }

    private static Style of(String name, int body, int header, int hover, int accent, int radius, Mode mode, int flags) {
        return new Style(name, rgb(body), rgb(header), rgb(hover), rgb(accent), radius, mode, flags);
    }

    private static Color rgb(int hex) {
        return new Color((hex >> 16) & 255, (hex >> 8) & 255, hex & 255, 255);
    }
}
