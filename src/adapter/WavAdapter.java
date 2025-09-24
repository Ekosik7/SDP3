package adapter;

public class WavAdapter implements Player {
    private final WavFile wav;
    public WavAdapter(WavFile wav) {
        this.wav = wav;
    }
    @Override
    public void play(String file) {
        wav.playWav(file);
    }
}
