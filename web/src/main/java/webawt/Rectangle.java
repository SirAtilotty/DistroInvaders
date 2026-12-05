package webawt;

public class Rectangle {
    public int x, y, width, height;

    public Rectangle(int x, int y, int width, int height) { this.x = x; this.y = y; this.width = width; this.height = height; }

    public boolean intersects(Rectangle r) {
        if (width <= 0 || height <= 0 || r.width <= 0 || r.height <= 0) return false;
        return r.x < x + width && r.x + r.width > x && r.y < y + height && r.y + r.height > y;
    }
}
