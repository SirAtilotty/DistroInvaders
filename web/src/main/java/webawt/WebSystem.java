package webawt;

/** Tarayıcıda program kapatılamaz: System.exit yerine sekmeyi kapatmasını söyleyen uyarı çıkar. */
public final class WebSystem {
    private WebSystem() {}

    public static void exit(String message) { Js.notice(message); }
}
