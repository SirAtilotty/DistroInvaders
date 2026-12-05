package webawt;

/** Tarayıcıda disk yok: dosyalar sayfanın window.webawtFiles içine koyduklarıdır. */
public class File {
    final String name;

    public File(String name) { this.name = name; }

    public boolean exists() { return Js.hasFile(name); }
}
