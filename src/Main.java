import adapter.*;

public class Main {
    public static void main(String[] args) {
        Player mp3 = new Mp3Player();
        MusicApp app1 = new MusicApp(mp3);
        app1.start("song.mp3");

        WavFile wav = new WavFile();
        Player wavAdapter = new WavAdapter(wav);
        MusicApp app2 = new MusicApp(wavAdapter);
        app2.start("track.wav");

        FlacFile flac = new FlacFile();
        Player flacAdapter = new FlacAdapter(flac);
        MusicApp app3 = new MusicApp(flacAdapter);
        app3.start("album.flac");
    }
}
