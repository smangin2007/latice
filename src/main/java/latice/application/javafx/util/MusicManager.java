package latice.application.javafx.util;

import javafx.scene.media.Media; 
import javafx.scene.media.MediaPlayer;

public class MusicManager {

    private static MediaPlayer menuMusic;
    private static double musicVolume = 0.12;
    private static double soundVolume = 0.50;

    public static double getMusicVolume() {
        return musicVolume;
    }

    public static double getSoundVolume() {
        return soundVolume;
    }

    public static void setMusicVolume(double volume) {
        musicVolume = volume;

        if (menuMusic != null) {
            menuMusic.setVolume(volume);
        }
    }

    public static void setSoundVolume(double volume) {
        soundVolume = volume;
    }
    
    private static MediaPlayer gameMusic;
    private static double gameMusicVolume = 0.12;

    public static void playGameMusic() {

        if (gameMusic == null) {
            Media media = new Media(
                MusicManager.class.getResource("/sounds/GameMusic.m4a").toExternalForm()
            );

            gameMusic = new MediaPlayer(media);
            gameMusic.setVolume(gameMusicVolume);
            gameMusic.setCycleCount(MediaPlayer.INDEFINITE);
        }

        if (gameMusic.getStatus() != MediaPlayer.Status.PLAYING) {
            gameMusic.play();
        }
    }

    public static void stopGameMusic() {
        if (gameMusic != null) {
            gameMusic.stop();
        }
    }

    public static void setGameMusicVolume(double volume) {
        gameMusicVolume = volume;

        if (gameMusic != null) {
            gameMusic.setVolume(volume);
        }
    }

    public static void playMenuMusic() {

        if (menuMusic == null) {

            Media media = new Media(
                MusicManager.class
                    .getResource("/sounds/MenuMusic.m4a")
                    .toExternalForm()
            );

            menuMusic = new MediaPlayer(media);

            menuMusic.setVolume(musicVolume);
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
    
    public static void stopAllMusic() {
        stopMenuMusic();
        stopGameMusic();
    }
}