package neonui;

import arc.graphics.Color;
import arc.scene.style.TextureRegionDrawable;
import mindustry.mod.Mod;
import mindustry.ui.Styles;
import mindustry.gen.Tex;

public class NeonUI extends Mod {

    private static final Color NEON_CYAN = Color.valueOf("00e5ff");
    private static final Color NEON_PINK = Color.valueOf("ff00aa");
    private static final Color DARK_BG = Color.valueOf("0a0a12");
    private static final Color DARK_PANEL = Color.valueOf("12121e");
    private static final Color DARK_PANEL_LIGHT = Color.valueOf("1a1a2e");
    private static final Color DARK_BORDER = Color.valueOf("2a2a4a");
    private static final Color TEXT_COLOR = Color.valueOf("e0e0ff");

    @Override
    public void init() {
        var whiteui = (TextureRegionDrawable) Tex.whiteui;

        Styles.black = whiteui.tint(DARK_BG);
        Styles.black9 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.9f);
        Styles.black8 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.8f);
        Styles.black6 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.6f);
        Styles.black5 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.5f);
        Styles.black3 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.3f);
        Styles.none = whiteui.tint(0, 0, 0, 0);
        Styles.grayPanel = whiteui.tint(DARK_PANEL);
        Styles.grayPanelDark = whiteui.tint(DARK_PANEL_LIGHT);
        Styles.flatDown = whiteui.tint(DARK_BORDER);
        Styles.flatOver = whiteui.tint(NEON_CYAN.r, NEON_CYAN.g, NEON_CYAN.b, 0.3f);
        Styles.accentDrawable = whiteui.tint(NEON_CYAN);

        Styles.defaultt.up = Styles.black;
        Styles.defaultt.over = Styles.flatOver;
        Styles.defaultt.down = Styles.flatDown;
        Styles.defaultt.fontColor = TEXT_COLOR;

        Styles.flatt.up = Styles.black;
        Styles.flatt.over = Styles.flatOver;
        Styles.flatt.down = Styles.flatDown;
        Styles.flatt.fontColor = TEXT_COLOR;

        Styles.grayt.up = Styles.grayPanel;
        Styles.grayt.over = Styles.flatOver;
        Styles.grayt.down = Styles.flatDown;
        Styles.grayt.fontColor = TEXT_COLOR;

        Styles.cleart.up = Styles.none;
        Styles.cleart.over = Styles.flatOver;
        Styles.cleart.down = Styles.flatDown;
        Styles.cleart.fontColor = TEXT_COLOR;

        Styles.flatTogglet.up = Styles.black;
        Styles.flatTogglet.over = Styles.flatOver;
        Styles.flatTogglet.down = Styles.flatDown;
        Styles.flatTogglet.checked = Styles.accentDrawable;
        Styles.flatTogglet.fontColor = TEXT_COLOR;

        Styles.togglet.up = Styles.black;
        Styles.togglet.over = Styles.flatOver;
        Styles.togglet.down = Styles.flatDown;
        Styles.togglet.checked = Styles.accentDrawable;
        Styles.togglet.fontColor = TEXT_COLOR;

        Styles.emptyi.imageUpColor = TEXT_COLOR;
        Styles.emptyi.imageOverColor = NEON_CYAN;
        Styles.emptyi.imageDownColor = NEON_PINK;
        Styles.emptyi.imageCheckedColor = NEON_CYAN;

        Styles.graySquarei.up = Styles.grayPanel;
        Styles.graySquarei.over = Styles.flatOver;
        Styles.graySquarei.down = Styles.flatDown;
        Styles.graySquarei.imageUpColor = TEXT_COLOR;
        Styles.graySquarei.imageOverColor = NEON_CYAN;

        Styles.flati.up = Styles.black;
        Styles.flati.over = Styles.flatOver;
        Styles.flati.down = Styles.flatDown;

        Styles.squarei.up = Styles.grayPanel;
        Styles.squarei.over = Styles.flatOver;
        Styles.squarei.down = Styles.flatDown;

        Styles.clearNonei.up = Styles.none;
        Styles.clearNonei.over = Styles.flatOver;
        Styles.clearNonei.down = Styles.flatDown;
        Styles.clearNonei.imageUpColor = TEXT_COLOR;
        Styles.clearNonei.imageOverColor = NEON_CYAN;

        Styles.cleari.up = Styles.black6;
        Styles.cleari.over = Styles.flatOver;
        Styles.cleari.down = Styles.flatDown;
        Styles.cleari.imageUpColor = TEXT_COLOR;

        if (Tex.pane instanceof TextureRegionDrawable d) {
            Styles.squarei.up = d.tint(NEON_CYAN);
            Styles.squarei.over = d.tint(NEON_CYAN);
            Styles.squarei.down = d.tint(NEON_PINK);
        }

        Styles.defaultLabel.fontColor = TEXT_COLOR;
        Styles.outlineLabel.fontColor = TEXT_COLOR;
        Styles.techLabel.fontColor = NEON_CYAN;

        Styles.defaultField.fontColor = TEXT_COLOR;
        Styles.defaultCheck.fontColor = TEXT_COLOR;

        Styles.defaultDialog.stageBackground = Styles.black9;
        Styles.defaultDialog.titleFontColor = NEON_CYAN;
        Styles.fullDialog.stageBackground = Styles.black;
        Styles.fullDialog.titleFontColor = NEON_CYAN;

        Styles.defaultTree.background = Styles.black5;
        Styles.defaultTree.over = Styles.flatOver;
    }
}
