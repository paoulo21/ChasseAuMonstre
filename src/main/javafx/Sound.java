
package main.javafx;
import javafx.application.Application;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class Sound extends Application {

    private String path;
    private Media media;
    private MediaPlayer mediaPlayer;
    private boolean songFinished;

    /**
     * Constructeur de la class Sound
     * @param path le chemin jusqu'au fichier audio
     */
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

    /**
     * Joue le son j'jusqu'a la fin */    
    public void runSong() {
        songFinished = false;

        // Utilisation d'un nouveau thread pour éviter les problèmes avec JavaFX Media
        Thread songThread = new Thread(() -> {
            playSong();

            while (!songFinished) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            stopSong();
        });

        songThread.start();
    }


    public static void main(String[] args) {
        Sound s = new Sound("src/main/resources/sounds/jump.mp3");

        s.runSong();
    }



    @Override
    public void start(javafx.stage.Stage primaryStage) {
        // Cette méthode est nécessaire pour étendre Application, mais elle peut rester vide ici.
    }


}
