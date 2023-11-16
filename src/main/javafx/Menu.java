package main.javafx;

import org.junit.jupiter.engine.Constants;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import main.java.Game;

/**
 * <p>La classe qui initialise le menu du jeu.</p>
 * @see Stage
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Menu extends Stage {
    /**
     * Bouton permettant de lancer la partie
     */
    private Button play;
    /**
     * Bouton permettant d'ouvrir les parametres'
     */
    private Button settings;
    public Game game = new Game();

    private Button exit;
    private Alert confirm;

    /**
     *  <p>Constructeur par défaut du menu</p>
     */
    public Menu() {
        initialize();
    }

    /**
     * initialise le menu
     */
    public void initialize() {
        setTitle("CHASSE AU MONSTRE");
        setResizable(false);

        AnchorPane root = new AnchorPane();
        root.setPrefSize(250, 200);

        VBox content = new VBox();
        content.setSpacing(10);
        content.setLayoutX(3);
        content.setLayoutY(0);

        play = new Button("Partie par défaut");
        play.setOnAction(event -> playParty());
        Settings set = new Settings(this);
        settings = new Button("Partie personalisée");
        settings.setOnAction(event -> set.showAndWait());
        confirm = new Alert(Alert.AlertType.CONFIRMATION,"Voulez-vous vraiment quitter le jeu ?");
        exit = new Button("Quitter");
        exit.setOnAction(event -> confirm.showAndWait().filter(response -> response == confirm.getButtonTypes().get(0)).ifPresent(response -> System.exit(0)));
        Label titre = new Label("Chasse au monstre");
        titre.setFont(new Font(20));
        content.getChildren().addAll(
            titre,
            play,
            settings,
            exit
        );

        root.getChildren().add(content);

        Scene scene = new Scene(root, 300, 300);
        setScene(scene);
    }


    public void playParty() {
        hide();
    }
}