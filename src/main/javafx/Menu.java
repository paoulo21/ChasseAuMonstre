package main.javafx;

import java.io.IOException;
import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Menu extends Stage {
    @FXML Button jouer;
    @FXML TextField tailleDuTableau;
    @FXML TextField nombreDeMurs;
    @FXML TextField nomMonstre;
    @FXML TextField nomChasseur;

    public static void main(String[] args) {
        Menu m = new Menu();
        m.show();
    }

    public void initialize() {
        URL url = getClass().getResource("Menu.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(url);

        try {
            AnchorPane root = fxmlLoader.load();
            Scene scene = new Scene(root, 800, 250);
            setScene(scene);
            setTitle("Test FXML");
            show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void jouerPartie(){
        this.close();
    }

    public TextField getTailleDuTableau() {
        return tailleDuTableau;
    }

    public TextField getNombreDeMurs() {
        return nombreDeMurs;
    }

    public TextField getNomMonstre() {
        return nomMonstre;
    }

    public TextField getNomChasseur() {
        return nomChasseur;
    }
}
