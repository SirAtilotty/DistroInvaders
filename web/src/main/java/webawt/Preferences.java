package webawt;

/** java.util.prefs.Preferences yerine: değerler tarayıcıda, bu sitenin localStorage'ında saklanır. */
public class Preferences {
    private static final Preferences USER = new Preferences();

    // shortcut: bütün paketler tek düğümü paylaşıyor; birden fazla oyun aynı sitede kayıt tutarsa ada paket eklenmeli
    public static Preferences userNodeForPackage(Class<?> c) { return USER; }

    public int getInt(String key, int def) {
        String v = Js.loadPref("webawt." + key);
        if (v == null) return def;
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return def; }
    }

    public void putInt(String key, int value) { Js.savePref("webawt." + key, Integer.toString(value)); }
}
