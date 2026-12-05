package webawt;

public class Timer {
    private final int delay;
    private final ActionListener listener;

    public Timer(int delay, ActionListener listener) { this.delay = delay; this.listener = listener; }

    public void start() { Js.every(delay, () -> listener.actionPerformed(new ActionEvent())); }
}
