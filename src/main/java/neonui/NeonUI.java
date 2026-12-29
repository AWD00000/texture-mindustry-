package neonui;

import arc.graphics.Color;
import arc.scene.style.Drawable;
import arc.scene.style.NinePatchDrawable;
import arc.scene.style.TextureRegionDrawable;
import mindustry.gen.Tex;
import mindustry.mod.Mod;
import mindustry.ui.Styles;

public class NeonUI extends Mod {

    private static final Color NEON_CYAN = Color.valueOf("00f0ff");
    private static final Color NEON_PINK = Color.valueOf("ff2a85");
    private static final Color NEON_BORDER = Color.valueOf("00f0ffcc");

    private static final Color DARK_BG = Color.valueOf("080c18");
    private static final Color DARK_CHAT = Color.valueOf("0e1630b8");
    private static final Color DARK_PANEL = Color.valueOf("161e3a");
    private static final Color DARK_PANEL_DARK = Color.valueOf("0e1428");
    private static final Color DARK_BORDER = Color.valueOf("ff2a85aa");
    private static final Color TEXT_COLOR = Color.valueOf("d8e4ff");

    private static Drawable tint(Drawable d, Color c) {
        if (d instanceof TextureRegionDrawable tr) {
            return tr.tint(c);
        }
        if (d instanceof NinePatchDrawable np) {
            return np.tint(c);
        }
        return d;
    }

    @Override
    public void init() {
        var whiteui = (TextureRegionDrawable) Tex.whiteui;

        Styles.black = whiteui.tint(DARK_BG);
        Styles.black9 = whiteui.tint("080c18e6");
        Styles.black8 = whiteui.tint("0b1024cc");
        Styles.black6 = whiteui.tint(DARK_CHAT);
        Styles.black5 = whiteui.tint("121c3c99");
        Styles.black3 = whiteui.tint("1a285466");
        Styles.none = whiteui.tint(0, 0, 0, 0);

        Styles.grayPanel = whiteui.tint(DARK_PANEL);
        Styles.grayPanelDark = whiteui.tint(DARK_PANEL_DARK);
        Styles.flatDown = whiteui.tint(DARK_BORDER);
        Styles.flatOver = whiteui.tint("00f0ff55");
        Styles.accentDrawable = whiteui.tint(NEON_CYAN);

        Drawable pane = tint(Tex.pane, NEON_BORDER);
        Drawable window = tint(Tex.windowEmpty, NEON_BORDER);
        Drawable button = tint(Tex.button, Color.valueOf("1c2848"));
        Drawable buttonOver = tint(Tex.buttonOver, NEON_BORDER);
        Drawable buttonDown = tint(Tex.buttonDown, NEON_PINK);

        Styles.defaultb.up = button;
        Styles.defaultb.over = buttonOver;
        Styles.defaultb.down = buttonDown;

        Styles.defaultt.up = button;
        Styles.defaultt.over = buttonOver;
        Styles.defaultt.down = buttonDown;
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

        Styles.togglet.up = button;
        Styles.togglet.over = buttonOver;
        Styles.togglet.down = buttonDown;
        Styles.togglet.checked = Styles.accentDrawable;
        Styles.togglet.fontColor = TEXT_COLOR;

        Styles.flatBordert.up = pane;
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

        Styles.squarei.up = pane;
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

        Styles.defaultDialog.background = window;
        Styles.defaultDialog.stageBackground = Styles.black9;
        Styles.defaultDialog.titleFontColor = NEON_CYAN;

        Styles.fullDialog.background = window;
        Styles.fullDialog.stageBackground = Styles.black;
        Styles.fullDialog.titleFontColor = NEON_CYAN;

        Styles.defaultTree.background = Styles.black5;
        Styles.defaultTree.over = Styles.flatOver;
    }
}
