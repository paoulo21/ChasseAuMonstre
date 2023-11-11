package main.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.File;

public class TestImage extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Utilisation du chemin absolu pour charger l'image
        String imagePath = "/media/illies/SD/Cours/SAE/G4_SAE3A/src/main/resources/herbe.png"; // Remplacez par le chemin absolu de votre image
        File imageFile = new File(imagePath);
        
        if (imageFile.exists()) {
            Image image = new Image(imageFile.toURI().toString());

            // Création d'une vue d'image
            ImageView imageView = new ImageView(image);

            // Création d'une mise en page et ajout de l'image
            StackPane root = new StackPane();
            root.getChildren().add(imageView);

            // Création de la scène
            Scene scene = new Scene(root, 400, 400);

            // Configuration de la scène et affichage de la fenêtre
            primaryStage.setTitle("Affichage d'une image en JavaFX");
            primaryStage.setScene(scene);
            primaryStage.show();
        } else {
            System.err.println("L'image n'a pas pu être trouvée : " + imagePath);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
