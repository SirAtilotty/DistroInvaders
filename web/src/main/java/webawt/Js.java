package webawt;

import org.teavm.jso.JSBody;
import org.teavm.jso.JSFunctor;
import org.teavm.jso.JSObject;

/** Tarayıcıya giden bütün çağrılar burada; diğer sınıflar yalnız bunları kullanır. */
public final class Js {
    // Not: TeaVM parametre adlarını b, c, d... diye kısaltır; script içindeki yerel değişkenlere tek harfli ad verme.
    private Js() {}

    @JSFunctor public interface Callback extends JSObject { void run(); }
    @JSFunctor public interface KeyCallback extends JSObject { void key(int code); }

    // --- canvas ---
    @JSBody(params = {"w", "h"}, script = "var canvas = document.createElement('canvas'); canvas.width = w; canvas.height = h; return canvas;")
    static native JSObject newCanvas(int w, int h);

    @JSBody(params = "c", script = "return c.getContext('2d');")
    static native JSObject context(JSObject c);

    @JSBody(params = {"o", "p"}, script = "return o[p];")
    static native int intProp(JSObject o, String p);

    /** Her çizimden önce: Java her paint'te yeni bir Graphics verir, dönüşümler sıfırdan başlar. */
    @JSBody(params = "g", script = "g.setTransform(1, 0, 0, 1, 0, 0); g.imageSmoothingQuality = 'high';")
    static native void reset(JSObject g);

    @JSBody(params = {"g", "s"}, script = "g.fillStyle = s; g.strokeStyle = s;")
    static native void style(JSObject g, String css);

    @JSBody(params = {"g", "s"}, script = "g.fillStyle = s; g.strokeStyle = s;")
    static native void style(JSObject g, JSObject paint);

    @JSBody(params = {"g", "x", "y", "w", "h"}, script = "g.fillRect(x, y, w, h);")
    static native void fillRect(JSObject g, int x, int y, int w, int h);

    // Java 1 piksellik çizgiyi pikselin ortasından çizer; canvas'ta +0.5 olmadan bulanık iki satıra yayılır.
    @JSBody(params = {"g", "a", "b", "c", "d"}, script = "g.lineWidth = 1; g.beginPath(); g.moveTo(a + 0.5, b + 0.5); g.lineTo(c + 0.5, d + 0.5); g.stroke();")
    static native void line(JSObject g, int x1, int y1, int x2, int y2);

    @JSBody(params = {"g", "x", "y", "w", "h"}, script = "g.lineWidth = 1; g.strokeRect(x + 0.5, y + 0.5, w, h);")
    static native void strokeRect(JSObject g, int x, int y, int w, int h);

    @JSBody(params = "g", script = "g.beginPath();")
    static native void beginPath(JSObject g);

    @JSBody(params = {"g", "x", "y"}, script = "g.lineTo(x, y);")
    static native void lineTo(JSObject g, int x, int y);

    @JSBody(params = "g", script = "g.closePath(); g.fill();")
    static native void closeAndFill(JSObject g);

    @JSBody(params = {"g", "x", "y"}, script = "g.scale(x, y);")
    static native void scale(JSObject g, double x, double y);

    @JSBody(params = {"g", "f"}, script = "g.font = f;")
    static native void font(JSObject g, String css);

    @JSBody(params = {"g", "s", "x", "y"}, script = "g.fillText(s, x, y);")
    static native void text(JSObject g, String s, int x, int y);

    @JSBody(params = {"g", "f", "s"}, script = "g.font = f; return g.measureText(s).width;")
    static native double measure(JSObject g, String css, String s);

    @JSBody(params = {"g", "i", "x", "y"}, script = "g.drawImage(i, x, y);")
    static native void image(JSObject g, JSObject img, int x, int y);

    @JSBody(params = {"g", "i", "x", "y", "w", "h"}, script = "g.drawImage(i, x, y, w, h);")
    static native void image(JSObject g, JSObject img, int x, int y, int w, int h);

    @JSBody(params = {"g", "x", "y", "r"}, script = "return g.createRadialGradient(x, y, 0, x, y, r);")
    static native JSObject radial(JSObject g, int x, int y, float r);

    @JSBody(params = {"p", "f", "c"}, script = "p.addColorStop(f, c);")
    static native void stop(JSObject gradient, float f, String css);

    /** Oyun penceresi sayfadaki #screen kutusunu doldurur (kutunun boyutunu sayfa belirler), keskin görünsün diye gerçek piksel sayısıyla. */
    @JSBody(params = "c", script = "var box = document.getElementById('screen') || document.body;"
            + " c.style.cssText = 'display:block;width:100%;height:100%'; box.appendChild(c);"
            + " var fit = function () { var ratio = window.devicePixelRatio || 1;"
            + " c.width = Math.round(box.clientWidth * ratio); c.height = Math.round(box.clientHeight * ratio); };"
            + " fit(); new ResizeObserver(fit).observe(box);")
    static native void fillScreen(JSObject c);

    // --- zaman ve klavye ---
    @JSBody(params = {"ms", "f"}, script = "setInterval(f, ms);")
    static native void every(int ms, Callback f);

    @JSBody(params = "f", script = "requestAnimationFrame(function () { f(); });")
    static native void nextFrame(Callback f);

    // Java'da Enter 10, tarayıcıda 13; ok tuşları, boşluk, harfler ve Esc iki tarafta aynı.
    @JSBody(params = {"down", "up"}, script = "var code = function (e) {"
            + " if ([32, 37, 38, 39, 40].indexOf(e.keyCode) >= 0) e.preventDefault();"
            + " return e.keyCode === 13 ? 10 : e.keyCode; };"
            + " addEventListener('keydown', function (e) { down(code(e)); });"
            + " addEventListener('keyup', function (e) { up(code(e)); });"
            // dokunmatik düğmeler için: sayfa window.webawtKey(javaKodu, basıldıMı) çağırır
            + " window.webawtKey = function (key, isDown) { (isDown ? down : up)(key); };")
    static native void onKeys(KeyCallback down, KeyCallback up);

    // --- dosyalar: sayfa, oyunun açacağı dosyaları window.webawtFiles içine koyar ---
    @JSBody(params = "n", script = "return !!(window.webawtFiles && webawtFiles[n]);")
    static native boolean hasFile(String name);

    @JSBody(params = "n", script = "return webawtFiles[n];")
    static native JSObject file(String name);

    @JSBody(params = "n", script = "return String(webawtFiles[n]);")
    static native String fileUrl(String name);

    // --- kayıt: Preferences tarayıcının localStorage'ında durur (gizli sekmede yazılamayabilir) ---
    @JSBody(params = "k", script = "try { return localStorage.getItem(k); } catch (err) { return null; }")
    static native String loadPref(String key);

    @JSBody(params = {"k", "v"}, script = "try { localStorage.setItem(k, v); } catch (err) {}")
    static native void savePref(String key, String value);

    /** Oyunun üstünde birkaç saniye görünen uyarı (sayfadaki #notice). */
    @JSBody(params = "t", script = "var box = document.getElementById('notice'); if (!box) return;"
            + " box.textContent = t; box.hidden = false; clearTimeout(box.timer);"
            + " box.timer = setTimeout(function () { box.hidden = true; }, 3500);")
    static native void notice(String text);

    // --- ses ---
    @JSBody(params = "u", script = "return new Audio(u);")
    static native JSObject newAudio(String url);

    @JSBody(params = {"a", "l"}, script = "a.loop = l;")
    static native void loop(JSObject a, boolean on);

    @JSBody(params = {"a", "v"}, script = "a.volume = v;")
    static native void volume(JSObject a, double v);

    // Tarayıcılar kullanıcı bir şeye basana kadar sesi engeller; engellenirse çalana kadar her basışta tekrar dener.
    // Dokunmatik ekranda izin parmak kalkınca (pointerup/touchend) gelir, değdiği anda (pointerdown) değil.
    @JSBody(params = "a", script = "a.play().catch(function () {"
            + " var events = ['keydown', 'pointerup', 'touchend', 'click'];"
            + " var go = function () { a.play().then(function () {"
            + " events.forEach(function (type) { removeEventListener(type, go, true); }); }).catch(function () {}); };"
            + " events.forEach(function (type) { addEventListener(type, go, true); }); });")
    static native void play(JSObject a);
}
