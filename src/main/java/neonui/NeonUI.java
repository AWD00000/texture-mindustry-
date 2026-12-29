package neonui;

import arc.graphics.Color;
import arc.scene.style.TextureRegionDrawable;
import mindustry.gen.Tex;
import mindustry.mod.Mod;
import mindustry.ui.Styles;

public class NeonUI extends Mod {

    private static final Color DARK_BG = Color.valueOf("080c18");
    private static final Color DARK_PANEL = Color.valueOf("161e3a");
    private static final Color DARK_PANEL_DARK = Color.valueOf("0e1428");
    private static final Color NEON_CYAN = Color.valueOf("00f0ff");
    private static final Color NEON_PINK = Color.valueOf("ff2a85");
    private static final Color TEXT_COLOR = Color.valueOf("d8e4ff");

    @Override
    public void init() {
        var whiteui = (TextureRegionDrawable) Tex.whiteui;

        Styles.black = whiteui.tint(DARK_BG);
        Styles.black9 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.9f);
        Styles.black8 = whiteui.tint(DARK_BG.r, DARK_BG.g, DARK_BG.b, 0.8f);
        Styles.black6 = whiteui.tint(0.05f, 0.09f, 0.19f, 0.7f);
        Styles.black5 = whiteui.tint(0.07f, 0.11f, 0.24f, 0.6f);
        Styles.black3 = whiteui.tint(0.10f, 0.16f, 0.33f, 0.4f);
        Styles.none = whiteui.tint(0, 0, 0, 0);

        Styles.grayPanel = whiteui.tint(DARK_PANEL);
        Styles.grayPanelDark = whiteui.tint(DARK_PANEL_DARK);
        Styles.flatDown = whiteui.tint(NEON_PINK.r, NEON_PINK.g, NEON_PINK.b, 0.8f);
        Styles.flatOver = whiteui.tint(NEON_CYAN.r, NEON_CYAN.g, NEON_CYAN.b, 0.35f);
        Styles.accentDrawable = whiteui.tint(NEON_CYAN);

        Styles.defaultb.up = whiteui.tint(0.11f, 0.16f, 0.28f, 1f);
        Styles.defaultb.over = Styles.flatOver;
        Styles.defaultb.down = Styles.flatDown;

        Styles.defaultt.up = whiteui.tint(0.11f, 0.16f, 0.28f, 1f);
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

        Styles.cleart.up = Styles.black6;
        Styles.cleart.over = Styles.flatOver;
        Styles.cleart.down = Styles.flatDown;
        Styles.cleart.fontColor = TEXT_COLOR;

        Styles.flatTogglet.up = Styles.black;
        Styles.flatTogglet.over = Styles.flatOver;
        Styles.flatTogglet.down = Styles.flatDown;
        Styles.flatTogglet.checked = Styles.accentDrawable;
        Styles.flatTogglet.fontColor = TEXT_COLOR;

        Styles.togglet.up = whiteui.tint(0.11f, 0.16f, 0.28f, 1f);
        Styles.togglet.over = Styles.flatOver;
        Styles.togglet.down = Styles.flatDown;
        Styles.togglet.checked = Styles.accentDrawable;
        Styles.togglet.fontColor = TEXT_COLOR;

        Styles.flatBordert.up = Styles.grayPanel;
        Styles.flatBordert.over = Styles.flatOver;
        Styles.flatBordert.down = Styles.flatDown;
        Styles.flatBordert.fontColor = TEXT_COLOR;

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

        Styles.clearTogglei.up = Styles.black6;
        Styles.clearTogglei.over = Styles.flatOver;
        Styles.clearTogglei.down = Styles.flatDown;
        Styles.clearTogglei.checked = Styles.accentDrawable;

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
