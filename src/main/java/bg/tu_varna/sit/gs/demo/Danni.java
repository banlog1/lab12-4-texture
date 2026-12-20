package bg.tu_varna.sit.gs.demo;

import org.joml.Vector3f;

// Промени данните тук, запази файла и стартирай Main отново.
public final class Danni {
    private Danni() {}

    // Име на файл от src/main/resources/textures/.
    // Можеш да избереш и roof-texture.jpg, planet-texture.jpg или sun-texture.jpg.
    public static final String TEXTURE = "brick-texture.jpg";

    // Колко пъти да се повтори снимката по хоризонтала и по вертикала.
    public static final float REPEAT_U = 2f;
    public static final float REPEAT_V = 3f;

    // Амбиентна светлина (R,G,B). Зелена = (0,1,0), бяла = (1,1,1).
    public static final Vector3f LIGHT = new Vector3f(0f, 1f, 0f);
    public static final Vector3f BACKGROUND = new Vector3f(0.9f, 0.9f, 0.9f);

    // Примерни размери по рисунката от упражнението.
    // Запази LEFT < INNER_X < RIGHT и BOTTOM < INNER_Y < TOP.
    // F──E
    // │  │
    // │  D────C
    // A───────B
    public static final float LEFT = -0.8f, INNER_X = -0.2f, RIGHT = 0.8f;
    public static final float BOTTOM = -1.0f, INNER_Y = -0.4f, TOP = 1.0f;
}
