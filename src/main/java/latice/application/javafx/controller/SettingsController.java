package latice.application.javafx.controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import latice.application.javafx.util.MusicManager;

public class SettingsController {

    @FXML
    private Slider musicSlider;

    @FXML
    private Slider soundSlider;

    private AudioClip buttonSound;

    @FXML
    public void initialize() {
        buttonSound = new AudioClip(
            getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
        );
        musicSlider.setValue(MusicManager.getMusicVolume() * 100);
        soundSlider.setValue(MusicManager.getSoundVolume() * 100);
        musicSlider.valueProperty().addListener(new ChangeListener<Number>() {

            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                MusicManager.setMusicVolume(newValue.doubleValue() / 100);
            }
        });
        soundSlider.valueProperty().addListener(new ChangeListener<Number>() {

            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                MusicManager.setSoundVolume(newValue.doubleValue() / 100);
            }
        });
        soundSlider.setOnMouseReleased(new EventHandler<MouseEvent>() {

            @Override
            public void handle(MouseEvent event) {
                playButtonSound();
            }
        });
    }

    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }

    @FXML
    public void closeSettings() {
        playButtonSound();
        Stage stage = (Stage) musicSlider.getScene().getWindow();
        stage.close();
    }
}