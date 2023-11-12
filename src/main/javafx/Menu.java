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

public class Menu extends Stage {
    private Button play;
    private TextField sizeTab;
    private TextField nbWall;
    private TextField nameMonster;
    private TextField nameHunter;

    public Menu() {
        initialize();
    }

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