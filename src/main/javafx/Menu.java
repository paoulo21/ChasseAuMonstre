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
    @FXML Button play;
    @FXML TextField sizeTab;
    @FXML TextField nbWall;
    @FXML TextField nameMonster;
    @FXML TextField nameHunter;

    public static void main(String[] args) {
    }
    

    public Menu() {
    	initialize();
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
            e.printStackTrace();
        }
    }


    public void playParty(){
        this.close();
    }

    public TextField getsizeTab() {
        return this.sizeTab;
    }

    public TextField getNbWall() {
        return this.nbWall;
    }

    public TextField getNameMonster() {
        return this.nameMonster;
    }

    public TextField getNameHunter() {
        return this.nameHunter;
    }
}
