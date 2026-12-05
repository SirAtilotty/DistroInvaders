package webawt;

public class FloatControl {
    public static final class Type {
        public static final Type MASTER_GAIN = new Type();
        private Type() {}
    }

    private final Clip clip;

    FloatControl(Clip clip) { this.clip = clip; }

    /** Desibel: -8 dB yaklaşık 0,4 ses seviyesi. */
    public void setValue(float db) { Js.volume(clip.audio, Math.min(1, Math.pow(10, db / 20))); }
}
