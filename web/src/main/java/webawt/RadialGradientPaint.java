package webawt;

import org.teavm.jso.JSObject;

public class RadialGradientPaint implements Paint {
    private final Point center;
    private final float radius;
    private final float[] fractions;
    private final Color[] colors;

    public RadialGradientPaint(Point center, float radius, float[] fractions, Color[] colors) {
        this.center = center; this.radius = radius; this.fractions = fractions; this.colors = colors;
    }

    JSObject create(JSObject ctx) {
        JSObject g = Js.radial(ctx, center.x, center.y, radius);
        for (int i = 0; i < fractions.length; i++) Js.stop(g, fractions[i], colors[i].css);
        return g;
    }
}
