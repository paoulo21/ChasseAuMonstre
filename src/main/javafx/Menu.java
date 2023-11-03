package main.javafx;

import java.io.IOException;
import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Menu extends Application {
    Button jouer;
    TextField tailleDuTableau;
    TextField nombreDeMurs;
    TextField nomMonstre;
    TextField nomChasseur;

    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) throws IOException {
        URL url = getClass().getResource("./Menu.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(url);
        AnchorPane root = (AnchorPane) fxmlLoader.load();
        Scene scene = new Scene(root, 300, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Test FXML");
        primaryStage.show();

    }

    public void jouerPartie(){

    }


    public void setParametre(){

    }
}
