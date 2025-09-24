package adapter;

public class MusicApp {
    private final Player p;
    public MusicApp(Player p) {
        this.p = p;
    }
    public void start(String file) {
        p.play(file);
    }
}
