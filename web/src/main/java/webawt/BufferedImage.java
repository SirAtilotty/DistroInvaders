package webawt;

import org.teavm.jso.JSObject;

/** Ya yüklenmiş bir resim ya da oyunun üstüne çizdiği gizli bir tuval. */
public class BufferedImage {
    public static final int TYPE_INT_ARGB = 2;
    final JSObject source;

    public BufferedImage(int width, int height, int type) { source = Js.newCanvas(width, height); }

    BufferedImage(JSObject loaded) { source = loaded; }

    public Graphics2D createGraphics() { return new Graphics2D(Js.context(source)); }
}
