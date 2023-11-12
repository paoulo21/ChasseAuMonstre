package main.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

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
     * Champ de texte permettant de rentrer la taille du plateau
     */
    private TextField sizeTab;
    /**
     * Champ de texte permettant de rentrer le nombre de mur
     */
    private TextField nbWall;
    /**
     * Champ de texte permettant de rentrer le nom du joueur du monstre
     */
    private TextField nameMonster;
    /**
     * Champ de texte permettant de rentrer le nom du joueur du chasseur
     */
    private TextField nameHunter;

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

        AnchorPane root = new AnchorPane();
        root.setPrefSize(250, 800);

        VBox content = new VBox();
        content.setSpacing(10);
        content.setLayoutX(3);
        content.setLayoutY(0);

        play = new Button("Jouer");
        play.setOnAction(event -> playParty());

        sizeTab = new TextField();
        nbWall = new TextField();
        nameMonster = new TextField();
        nameHunter = new TextField();

        content.getChildren().addAll(
                createLabel("Chasse au Monstre", 20),
                createLabel("Plateau"),
                createLabelAndTextField("Taille du plateau", sizeTab),
                createLabelAndTextField("Nombre de mur(s)", nbWall),
                createLabel("Monstre"),
                createLabelAndTextField("Nom", nameMonster),
                createLabel("Chasseur"),
                createLabelAndTextField("Nom", nameHunter),
                play
        );

        root.getChildren().add(content);

        Scene scene = new Scene(root, 250, 600);
        setScene(scene);
    }

    private Label createLabel(String text, double fontSize) {
        Label label = new Label(text);
        label.setFont(new Font(fontSize));
        label.setPadding(new Insets(0, 0, 20, 0));
        return label;
    }

    private Label createLabel(String text) {
        return createLabel(text, 10);
    }

    private VBox createLabelAndTextField(String labelText, TextField textField) {
        Label label = createLabel(labelText);
        textField.setPrefWidth(200);
        VBox container = new VBox();
        container.setSpacing(10);
        container.getChildren().addAll(label, textField);
        return container;
    }

    public void playParty() {
        hide();
    }
}