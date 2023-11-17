package main.javafx;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.File;

public class Sond extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        String audioFilePath = "src/main/resources/sounds/test.mp3";
        Media media = new Media(new File(audioFilePath).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
		
        Button playButton = new Button("Play");
		Button stopButton = new Button("Stop");
		Button exitButton = new Button("Exit");
		VBox vbox = new VBox();

        playButton.setOnAction(e -> mediaPlayer.play());
		stopButton.setOnAction(e -> mediaPlayer.stop());
		exitButton.setOnAction(e-> System.exit(1));

		vbox.getChildren().addAll(playButton,stopButton,exitButton);

        StackPane root = new StackPane();
        root.getChildren().addAll(vbox);
        Scene scene = new Scene(root, 300, 250);
        primaryStage.setTitle("Audio Player");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
