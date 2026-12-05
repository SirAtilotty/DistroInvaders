package webawt;

public final class SwingUtilities {
    private SwingUtilities() {}

    public static void invokeLater(Runnable r) { r.run(); }
}
