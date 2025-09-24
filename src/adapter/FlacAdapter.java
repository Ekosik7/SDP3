package adapter;

public class FlacAdapter implements Player {
    private final FlacFile flac;

    public FlacAdapter(FlacFile flac) {
        this.flac = flac;
    }

    @Override
    public void play(String file) {
        flac.startFlac(file);
    }
}
