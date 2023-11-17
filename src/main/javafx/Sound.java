
package main.javafx;
import javafx.application.Application;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class Sound extends Application {

    private String path;
    private Media media;
    private MediaPlayer mediaPlayer;
    private boolean songFinished;

    public Sound(String path) {
        this.path = path;
        media = new Media(new File(path).toURI().toString());
        mediaPlayer = new MediaPlayer(media);

        mediaPlayer.setOnEndOfMedia(() -> {
            songFinished = true; 
        });
    }



    private void playSong() {
        mediaPlayer.play();
    }

    private void stopSong() {
        mediaPlayer.stop();
    }

    public void runSong() {
        songFinished = false; 

        playSong();

        while (!songFinished) {
            try {
                Thread.sleep(100);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        stopSong();
    }


    public static void main(String[] args) {
        String path = "src/main/resources/sounds/jump.mp3";
        Sound s = new Sound(path);
        while (true) {
            s.runSong();
        }

    }

    @Override
    public void start(javafx.stage.Stage primaryStage) {
        // Cette méthode est nécessaire pour étendre Application, mais elle peut rester vide ici.
    }


}
