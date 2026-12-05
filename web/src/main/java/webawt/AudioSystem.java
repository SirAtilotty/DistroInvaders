package webawt;

public final class AudioSystem {
    private AudioSystem() {}

    public static AudioInputStream getAudioInputStream(File f) { return new AudioInputStream(f.name); }

    public static Clip getClip() { return new Clip(); }
}
