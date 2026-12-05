package webawt;

import org.teavm.jso.JSObject;

/** Sesi tarayıcının ses oynatıcısı çalar; sayfa bgm.wav adına küçük bir MP3 bağlar, inerken çalmaya başlar. */
public class Clip {
    public static final int LOOP_CONTINUOUSLY = -1;
    JSObject audio;

    public void open(AudioInputStream in) { audio = Js.newAudio(Js.fileUrl(in.name)); }

    public boolean isControlSupported(FloatControl.Type type) { return type == FloatControl.Type.MASTER_GAIN; }

    public FloatControl getControl(FloatControl.Type type) { return new FloatControl(this); }

    // shortcut: yalnız sonsuz döngü var; Java'daki "n kez tekrarla" desteklenmiyor
    public void loop(int count) { Js.loop(audio, count == LOOP_CONTINUOUSLY); Js.play(audio); }

    public void start() { Js.play(audio); }
}
