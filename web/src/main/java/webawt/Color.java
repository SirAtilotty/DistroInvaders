package webawt;

public class Color implements Paint {
    public static final Color WHITE = new Color(255, 255, 255);
    final String css;

    public Color(int r, int g, int b) { this(r, g, b, 255); }

    public Color(int r, int g, int b, int a) { css = "rgba(" + r + "," + g + "," + b + "," + (a / 255.0) + ")"; }
}
