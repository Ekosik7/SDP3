package adapter;

public class Mp3Player implements Player {
    @Override
    public void play(String file) {
        System.out.println("Playing mp3: " + file);
    }
}
