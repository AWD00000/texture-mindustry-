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
    private static final Color TEXT_NEON = Color.valueOf("9ef0ff");
    private static final Color DARK_BLUE = Color.valueOf("0a1024");
    private static final Color DARK_PANEL = Color.valueOf("101a38");
    private static final Color DARK_BORDER = Color.valueOf("00f0ffcc");

    private static void setTint(Drawable d, Color c) {
        if (d == null) return;
        if (d instanceof TextureRegionDrawable tr) {
            tr.tint.set(c);
        } else if (d instanceof NinePatchDrawable np) {
            np.tint.set(c);
        }
    }

    @Override
    public void init() {
        // Меняем цвета существующих Drawable НА МЕСТЕ,
        // чтобы уже созданные HUD, чат, миникарта и тулбар увидели изменения.
        setTint(Styles.black, DARK_BLUE);
        setTint(Styles.black9, new Color(0.03f, 0.05f, 0.12f, 0.92f));
        setTint(Styles.black8, new Color(0.04f, 0.06f, 0.14f, 0.85f));
        setTint(Styles.black6, new Color(0.05f, 0.09f, 0.20f, 0.78f)); // чат, HUD, подложки
        setTint(Styles.black5, new Color(0.06f, 0.11f, 0.24f, 0.65f));
        setTint(Styles.black3, new Color(0.08f, 0.14f, 0.30f, 0.45f));

        setTint(Styles.grayPanel, DARK_PANEL);
        setTint(Styles.grayPanelDark, new Color(0.04f, 0.07f, 0.15f, 1f));
        setTint(Styles.flatDown, NEON_PINK);
        setTint(Styles.flatOver, new Color(0f, 0.94f, 1f, 0.35f));
        setTint(Styles.accentDrawable, NEON_CYAN);

        // Рамки, окна, кнопки, панели
        setTint(Tex.pane, DARK_BORDER);        // рамка миникарты, тулбар, слоты
        setTint(Tex.windowEmpty, DARK_BORDER); // окна диалогов
        setTint(Tex.button, new Color(0.07f, 0.12f, 0.25f, 1f));
        setTint(Tex.buttonOver, NEON_CYAN);
        setTint(Tex.buttonDown, NEON_PINK);

        // Тексты и кнопки
        Styles.defaultt.fontColor = TEXT_NEON;
        Styles.defaultt.over = Styles.flatOver;
        Styles.defaultt.down = Styles.flatDown;

        Styles.flatt.fontColor = TEXT_NEON;
        Styles.grayt.fontColor = TEXT_NEON;
        Styles.cleart.fontColor = TEXT_NEON;
        Styles.flatTogglet.fontColor = TEXT_NEON;
        Styles.togglet.fontColor = TEXT_NEON;
        Styles.flatBordert.fontColor = TEXT_NEON;

        Styles.defaultLabel.fontColor = TEXT_NEON;
        Styles.outlineLabel.fontColor = TEXT_NEON;
        Styles.techLabel.fontColor = NEON_CYAN;
        Styles.monoLabel.fontColor = TEXT_NEON;

        Styles.defaultField.fontColor = TEXT_NEON;
        Styles.defaultCheck.fontColor = TEXT_NEON;

        // Иконки в HUD и тулбаре (кнопка "Командовать", верхние кнопки и т.д.)
        Styles.emptyi.imageUpColor = TEXT_NEON;
        Styles.emptyi.imageOverColor = NEON_CYAN;
        Styles.emptyi.imageDownColor = NEON_PINK;
        Styles.emptyi.imageCheckedColor = NEON_CYAN;

        Styles.graySquarei.imageUpColor = TEXT_NEON;
        Styles.graySquarei.imageOverColor = NEON_CYAN;

        Styles.clearNonei.imageUpColor = TEXT_NEON;
        Styles.clearNonei.imageOverColor = NEON_CYAN;

        Styles.cleari.imageUpColor = TEXT_NEON;
        Styles.clearTogglei.imageUpColor = TEXT_NEON;
        Styles.clearTogglei.imageOverColor = NEON_CYAN;
        Styles.clearTogglei.imageCheckedColor = NEON_CYAN;

        Styles.defaultDialog.titleFontColor = NEON_CYAN;
        Styles.fullDialog.titleFontColor = NEON_CYAN;
    }
}
