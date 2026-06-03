package latice.application.javafx.util;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class MusicManager {

    private static MediaPlayer menuMusic;

    public static void playMenuMusic() {

        if (menuMusic == null) {

            Media media = new Media(
                MusicManager.class
                    .getResource("/sounds/MenuMusic.m4a")
                    .toExternalForm()
            );

            menuMusic = new MediaPlayer(media);

            menuMusic.setVolume(0.12);
            menuMusic.setCycleCount(MediaPlayer.INDEFINITE);
        }

        if (menuMusic.getStatus() != MediaPlayer.Status.PLAYING) {
            menuMusic.play();
        }
    }

    public static void stopMenuMusic() {
        if (menuMusic != null) {
            menuMusic.stop();
        }
    }
}