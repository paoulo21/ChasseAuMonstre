package main.javafx;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TestImage extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Image Viewer with URL");

        // Créer un champ de texte pour l'URL
        TextField urlTextField = new TextField();
        urlTextField.setPromptText("src/main/resources/herbe.png");

        // Créer un bouton pour afficher l'image
        Button showImageButton = new Button("Afficher l'image");
        ImageView imageView = new ImageView();

        showImageButton.setOnAction(e -> {
            String imageUrl = urlTextField.getText();
            if (!imageUrl.isEmpty()) {
                openImageFromURL(imageUrl, imageView);
            }
        });

        // Créer une mise en page VBox
        VBox vbox = new VBox(10); // espacement vertical de 10 pixels
        vbox.getChildren().addAll(urlTextField, showImageButton, imageView);

        // Créer une scène avec la VBox
        Scene scene = new Scene(vbox, 400, 300);

        // Définir la scène et afficher la fenêtre
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Fonction qui ouvre l'image à partir de l'URL
    private void openImageFromURL(String imageUrl, ImageView imageView) {
        try {
            System.out.println("Tentative de chargement de l'image depuis : " + imageUrl);
            // Spécifiez l'URL de l'image ici
            Image image = new Image(imageUrl);
            imageView.setImage(image);
            System.out.println("Image chargée avec succès !");
        } catch (Exception e) {
            System.out.println("Erreur lors du chargement de l'image : " + e.getMessage());
            e.printStackTrace(); // Affichez la trace complète de l'erreur
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
