package webawt;

import org.teavm.jso.JSObject;

public class FontMetrics {
    private final JSObject ctx;
    private final Font font;

    FontMetrics(JSObject ctx, Font font) { this.ctx = ctx; this.font = font; }

    public int stringWidth(String s) { return (int) Math.round(Js.measure(ctx, font.css, s)); }
}
