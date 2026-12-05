package webawt;

public class Font {
    public static final int PLAIN = 0, BOLD = 1, ITALIC = 2;
    final String css;

    public Font(String name, int style, int size) {
        // shortcut: yalnız oyunun kullandığı "Monospaced" eşleniyor, diğer adlar sans-serif olur
        String family = name.equals("Monospaced") ? "'DejaVu Sans Mono', monospace" : "sans-serif";
        css = ((style & ITALIC) != 0 ? "italic " : "") + ((style & BOLD) != 0 ? "bold " : "") + size + "px " + family;
    }
}
