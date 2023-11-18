package main.javafx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.junit.jupiter.engine.Constants;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.java.Game;
import javafx.geometry.Pos;

public class Menu extends Stage {
    private Button play;
    private Button settings;
    private Button rules;
    public Game game = new Game();
    private Button exit;
    private Alert confirm;

    public Menu() {
        initialize();
    }

    /**
     * Initilise la page du menu
     */
    public void initialize() {
        setTitle("CHASSE AU MONSTRE");
        setResizable(false);

        VBox content = new VBox();
        content.setSpacing(20);
        content.setAlignment(Pos.CENTER);

        play = new Button("Partie par défaut");
        play.setOnAction(event -> playParty());

        Settings set = new Settings(this);
        settings = new Button("Partie personnalisée");
        settings.setOnAction(event -> set.showAndWait());

        confirm = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment quitter le jeu ?");
        exit = new Button("Quitter");
        exit.setOnAction(event -> confirm.showAndWait().filter(response -> response == confirm.getButtonTypes().get(0)).ifPresent(response -> System.exit(0)));
        rules = new Button("Règles du jeu");
        rules.setOnAction(e->showPopup("src/main/resources/rules.txt"));
        Label title = new Label("Chasse au monstre");
        title.setFont(new Font(20));
        content.getChildren().addAll(
            title,
            play,
            settings,
            rules,
            exit
        );

        Scene scene = new Scene(content, 300, 300);
        setScene(scene);
    }

    public void playParty() {
        hide();
    }


    /**
     * Affiche une page de PopUp
     * @param filePath le chemin vers un fichier texte
     */
    private void showPopup(String filePath) {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Règles");

        VBox popupVBox = new VBox(10);

        Label textArea = new Label(readFile(filePath));
        textArea.setWrapText(true);

        Button closeButton = new Button("Fermer");
        closeButton.setOnAction(e -> popupStage.close());

        popupVBox.getChildren().addAll(textArea, closeButton);

        Scene popupScene = new Scene(popupVBox, 300, 200);
        popupStage.setScene(popupScene);

        popupStage.showAndWait();
    }



    /**
     * Recupere le contenu d'un fichier texte
     * @param filePath chemin vers le fichier texte
     * @return le contenu du fichier
     */
    private String readFile(String filePath) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }

}
