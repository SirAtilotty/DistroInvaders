package webawt;

public class JFrame {
    public static final int MAXIMIZED_BOTH = 6, EXIT_ON_CLOSE = 3;
    private JPanel content;

    public JFrame(String title) {}

    public void setUndecorated(boolean undecorated) {}

    public void setExtendedState(int state) {}

    public void setDefaultCloseOperation(int operation) {}

    public void add(JPanel panel) { content = panel; }

    public void setVisible(boolean visible) { if (visible && content != null) Js.fillWindow(content.canvas); }
}
