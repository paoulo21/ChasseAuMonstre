package main.javafx.visual;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class Sound {

    private String path;
    private Media media;
    private MediaPlayer mediaPlayer;

    /**
     * Constructeur de la classe Sound
     * @param path le chemin jusqu'au fichier audio
     */
    public Sound(String path) {
        this.path = path;
        media = new Media(new File(path).toURI().toString());
        mediaPlayer = new MediaPlayer(media);
    }

    /**
     * Permet de récupérer le chemin du fichier audio
     * @return le chemin du fichier audio
     */
    public String getPath() {
        return this.path;
    }

    /**
     * Permet de modifier le chemin du fichier audio
     * @param path le nouveau chemin du fichier audio
     */
    public void setPath(String path) {
        this.path = path;
    }

    /**
     * Joue le son jusqu'à la fin
     * @param volume Le volume du son (entre 0 et 1)
     */
    public void playSong(double volume) {
        mediaPlayer.setVolume(volume);
        mediaPlayer.play();
    }

    /**
     * Arrête la lecture du son
     */
    public void stopSong() {
        mediaPlayer.stop();
    }

    // Ajoutez d'autres méthodes si nécessaire

}
