package webawt;

public class KeyEvent {
    public static final int VK_ENTER = 10, VK_ESCAPE = 27, VK_SPACE = 32,
            VK_LEFT = 37, VK_UP = 38, VK_RIGHT = 39, VK_DOWN = 40, VK_L = 76, VK_R = 82;
    private final int code;

    KeyEvent(int code) { this.code = code; }

    public int getKeyCode() { return code; }
}
