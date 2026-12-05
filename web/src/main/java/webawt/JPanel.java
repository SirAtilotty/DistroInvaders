package webawt;

import org.teavm.jso.JSObject;

public class JPanel {
    final JSObject canvas = Js.newCanvas(1, 1);
    private final JSObject ctx = Js.context(canvas);
    private Color background;
    private boolean paintQueued;

    public void setBackground(Color c) { background = c; }

    public void setFocusable(boolean focusable) {}

    // shortcut: keyTyped iletilmiyor (oyun kullanmıyor)
    public void addKeyListener(KeyListener l) {
        Js.onKeys(code -> l.keyPressed(new KeyEvent(code)), code -> l.keyReleased(new KeyEvent(code)));
    }

    public int getWidth() { return Js.intProp(canvas, "width"); }

    public int getHeight() { return Js.intProp(canvas, "height"); }

    protected void paintComponent(Graphics g) {
        if (background == null) return;
        g.setColor(background);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    /** Swing gibi: art arda gelen repaint'ler tek çizime toplanır, ekran yenilenirken çizilir. */
    public void repaint() {
        if (paintQueued) return;
        paintQueued = true;
        Js.nextFrame(() -> {
            paintQueued = false;
            Js.reset(ctx);
            paintComponent(new Graphics2D(ctx));
        });
    }
}
