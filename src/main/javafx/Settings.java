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

    private boolean isImageOn;

    private Button music;

    private Button image;

    private Button cancel;

    protected MediaPlayer media_player;

    private static final String PATH = "src/main/resources/";

    private static final int TITLE = 20;

    private static final int SUBTITLE = 13;

    private static final int TEXT = 10;

    /**
     *  <p>Constructeur par défaut du menu</p>
     */
    public Settings(Menu parent) {
        initialize(parent);
    }

    private void playHitSound(String fileName){
		String path = PATH + fileName + ".mp3";
		Media media = new Media(new File(path).toURI().toString());
		media_player = new MediaPlayer(media);
		MediaView viewer = new MediaView(media_player);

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
        root.setPrefSize(250, 600);

        VBox content = new VBox();
        content.setSpacing(10);
        content.setLayoutX(5);
        content.setLayoutY(0);

        confirm = new Button("Confirmer");
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(),sizeTabX.getValue(),new Monster(nameMonster.getText()),new Hunter(nameHunter.getText()));
            hide();
            parent.hide();
        });
        cancel = new Button("Annuler");
        cancel.setOnAction(event -> {
            hide();
            parent.show();
        });
        image = new Button("On");
        image.setOnAction(event -> {
            if(isImageOn){
                isImageOn = false;
                image.setText("Off");
            

            }else{
                isImageOn = true;
                image.setText("On");
               
            }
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
                System.out.println("Chemin du fichier audio : " + media_player.getMedia().getSource());
            }
        });

        sizeTabX = new Spinner<>(PlateauStage.getSizeMin(),PlateauStage.getSizeMax(),PlateauStage.getSizeDefaut());
        sizeTabY = new Spinner<>(PlateauStage.getSizeMin(),PlateauStage.getSizeMax(),PlateauStage.getSizeDefaut());
        nameMonster = new TextField();
        nameHunter = new TextField();

        content.getChildren().addAll(
            createLabel("Partie personalisée", TITLE),
            createLabel("Longueur du plateau", SUBTITLE),
            sizeTabX,
            createLabel("Hauteur du plateau", SUBTITLE),
            sizeTabY,
            createLabelAndTextField("Nom du monstre", nameMonster, SUBTITLE),
            createLabelAndTextField("Nom du chasseur", nameHunter, SUBTITLE),
            createLabel("Musique",SUBTITLE),
            music,
            confirm,
            cancel
        );

        root.getChildren().add(content);

        Scene scene = new Scene(root, 250, 600);
        setScene(scene);
    }

    private Label createLabel(String text, double fontSize) {
        Label label = new Label(text);
        label.setFont(new Font(fontSize));
        label.setPadding(new Insets(0, 0, 5, 0));
        return label;
    }

    private VBox createLabelAndTextField(String labelText, TextField textField,int size) {
        Label label = createLabel(labelText,size );
        textField.setPrefWidth(200);
        VBox container = new VBox();
        container.setSpacing(10);
        container.getChildren().addAll(label, textField);
        return container;
    }
}
