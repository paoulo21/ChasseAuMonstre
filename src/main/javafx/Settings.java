package main.javafx;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.java.Game;
import main.java.Hunter;
import main.java.Monster;

public class Settings extends Stage {
    /**
     * Bouton permettant de confirmer le changement de parametre
     */
    private Button confirm;
    /**
     * Champ de texte permettant de rentrer la longueur du plateau
     */
    private Spinner<Integer> sizeTabX;
    /**
     * Champ de texte permettant de rentrer la hauteur du plateau
     */
    private Spinner<Integer> sizeTabY;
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
    public Settings(Menu parent) {
        initialize(parent);
    }

    /**
     * initialise le menu
     */
    public void initialize(Menu parent) {
        initModality(Modality.WINDOW_MODAL);
        initOwner(parent);
        setTitle("Parametres");

        AnchorPane root = new AnchorPane();
        root.setPrefSize(250, 800);

        VBox content = new VBox();
        content.setSpacing(10);
        content.setLayoutX(3);
        content.setLayoutY(0);

        confirm = new Button("Confirmer");
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(),sizeTabX.getValue(),new Monster(nameMonster.getText()),new Hunter(nameHunter.getText()));
            hide();
            parent.hide();
        });

        sizeTabX = new Spinner<>(3,15,5);
        sizeTabY = new Spinner<>(3,15,5);
        nameMonster = new TextField();
        nameHunter = new TextField();

        content.getChildren().addAll(
                createLabel("Parametre de la partie", 20),
                createLabel("Longueur du plateau du plateau"),
                sizeTabX,
                createLabel("Hauteur du plateau"),
                sizeTabY,
                createLabel("Monstre"),
                createLabelAndTextField("Nom", nameMonster),
                createLabel("Chasseur"),
                createLabelAndTextField("Nom", nameHunter),
                confirm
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
}
