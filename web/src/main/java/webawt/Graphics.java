package webawt;

import org.teavm.jso.JSObject;

/** java.awt.Graphics/Graphics2D'nin oyunun kullandığı kısmı; tarayıcının 2D tuvaline çizer. */
public class Graphics {
    final JSObject ctx;
    private Font font = new Font("Dialog", Font.PLAIN, 12);

    Graphics(JSObject ctx) { this.ctx = ctx; }

    public void setColor(Color c) { Js.style(ctx, c.css); }

    public void setPaint(Paint p) {
        if (p instanceof Color) Js.style(ctx, ((Color) p).css);
        else Js.style(ctx, ((RadialGradientPaint) p).create(ctx));
    }

    public void setFont(Font f) { font = f; Js.font(ctx, f.css); }

    public FontMetrics getFontMetrics() { return new FontMetrics(ctx, font); }

    public void fillRect(int x, int y, int w, int h) { Js.fillRect(ctx, x, y, w, h); }

    public void drawRect(int x, int y, int w, int h) { Js.strokeRect(ctx, x, y, w, h); }

    public void drawLine(int x1, int y1, int x2, int y2) { Js.line(ctx, x1, y1, x2, y2); }

    public void fillPolygon(int[] xs, int[] ys, int n) {
        Js.beginPath(ctx);
        for (int i = 0; i < n; i++) Js.lineTo(ctx, xs[i], ys[i]);
        Js.closeAndFill(ctx);
    }

    public void drawString(String s, int x, int y) { Js.text(ctx, s, x, y); }

    public boolean drawImage(BufferedImage img, int x, int y, Object observer) { Js.image(ctx, img.source, x, y); return true; }

    public boolean drawImage(BufferedImage img, int x, int y, int w, int h, Object observer) { Js.image(ctx, img.source, x, y, w, h); return true; }

    public void scale(double sx, double sy) { Js.scale(ctx, sx, sy); }

    public void setRenderingHint(Object key, Object value) {} // tuval zaten yumuşatarak çizer

    public void dispose() {}
}
