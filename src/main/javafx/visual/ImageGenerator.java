package main.javafx.visual;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.File;

public class ImageGenerator {


    public static ImageView getImage(String imagePath) {
        File imageFile = new File(imagePath);        
        
        if (imageFile.exists()) {
            Image image = new Image(imageFile.toURI().toString());

            return new ImageView(image);

        } else {
            System.err.println("L'image n'a pas pu être trouvée : " + imagePath);
        }
        return null;
    }

}
