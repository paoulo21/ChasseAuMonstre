package main.javafx;

import java.io.File;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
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

    private boolean isMusicOn;

    private Button music;

    protected MediaPlayer media_player;

    /**
     *  <p>Constructeur par défaut du menu</p>
     */
    public Settings(Menu parent) {
        initialize(parent);
    }

    private void playHitSound(String fileName){
        // .mp3 / .m4a / .mpeg / ...
		String path = "src/main/resources/" + fileName + ".mp3";
		Media media = new Media(new File(path).toURI().toString());
		media_player = new MediaPlayer(media);
		MediaView viewer = new MediaView(media_player);

		// Ajuster automatiquement la vue vidéo à la taille de la scène :
		DoubleProperty width = viewer.fitWidthProperty();
		DoubleProperty height = viewer.fitHeightProperty();
		width.bind(Bindings.selectDouble(viewer.sceneProperty(), "width"));
		height.bind(Bindings.selectDouble(viewer.sceneProperty(), "height"));
		viewer.setPreserveRatio(true);

		StackPane root = new StackPane();
		root.getChildren().add(viewer);

		// Création de la scène :
		media_player.play();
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
        content.setSpacing(5);
        content.setLayoutX(3);
        content.setLayoutY(0);

        confirm = new Button("Confirmer");
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(),sizeTabX.getValue(),new Monster(nameMonster.getText()),new Hunter(nameHunter.getText()));
            hide();
            parent.hide();
        });
        music = new Button("On");
        music.setOnAction(event -> {
            if(isMusicOn){
                isMusicOn = false;
                music.setText("Off");
                media_player.stop();
            }else{
                isMusicOn = true;
                music.setText("On");
                playHitSound("test");
            }
        });

        sizeTabX = new Spinner<>(PlateauStage.getSizeMin(),PlateauStage.getSizeMax(),PlateauStage.getSizeDefaut());
        sizeTabY = new Spinner<>(PlateauStage.getSizeMin(),PlateauStage.getSizeMax(),PlateauStage.getSizeDefaut());
        nameMonster = new TextField();
        nameHunter = new TextField();

        content.getChildren().addAll(
            createLabel("Partie personalisée", 20),
            createLabel("Longueur du plateau du plateau"),
            sizeTabX,
            createLabel("Hauteur du plateau"),
            sizeTabY,
            createLabel("Monstre"),
            createLabelAndTextField("Nom", nameMonster),
            createLabel("Chasseur"),
            createLabelAndTextField("Nom", nameHunter),
            createLabel("Musique"),
            music,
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
