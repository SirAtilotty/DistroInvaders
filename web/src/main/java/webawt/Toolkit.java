package webawt;

public class Toolkit {
    private static final Toolkit DEFAULT = new Toolkit();

    public static Toolkit getDefaultToolkit() { return DEFAULT; }

    public void sync() {}
}
