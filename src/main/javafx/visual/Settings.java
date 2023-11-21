package main.javafx.visual;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.java.Game;
import main.java.actors.Hunter;
import main.java.actors.Monster;
import main.javafx.party.PlateauStage;

import java.io.File;
import java.util.Arrays;

public class Settings extends Stage {

    private Button confirm;
    private Spinner<Integer> sizeTabX;
    private Spinner<Integer> sizeTabY;
    private Spinner<String> texture;
    private TextField nameMonster;
    private TextField nameHunter;
    private boolean isMusicOn;
    private boolean isImageOn;
    private Button music;
    private Button image;
    private Button cancel;
    private Alert youSure;
    private MediaPlayer mediaPlayer;
    private Slider volumeChoice ;
    private CheckBox moreMove;
    private ListView<String> list;
    private String texturePack;
    private static final String PATH = "src/main/resources/sounds/";
    private static final int TITLE = 20;
    private static final int SUBTITLE = 13;
    private static final int TEXT = 10;
    private double initialVolume = 50.0;

    public Settings(Menu parent) {
        initialize(parent);
    }

    public void initialize(Menu parent) {
        initModality(Modality.WINDOW_MODAL);
        initOwner(parent);
        setTitle("Parametres");
        setResizable(false);

        GridPane root = new GridPane();
        root.setVgap(10);
        root.setHgap(10);
        root.setPadding(new Insets(10));

        VBox content = new VBox();
        content.setSpacing(5);

        confirm = new Button("Confirmer");
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(), sizeTabX.getValue(), new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
            hide();
            parent.hide();
        });

        moreMove = new CheckBox("désactivé");
        youSure = new Alert(Alert.AlertType.INFORMATION, "Préférences seront sauvegardées jusqu'à fermeture du jeu.");
        youSure.initModality(Modality.APPLICATION_MODAL);
        youSure.setTitle("Retour au menu principal ?");
        youSure.setHeaderText("Retourner au menu principal");
        youSure.getButtonTypes().setAll(new ButtonType("Oui"), new ButtonType("Non"));
        cancel = new Button("Annuler");
        cancel.setOnAction(event -> {
            youSure.showAndWait().filter(response -> response == youSure.getButtonTypes().get(0)).ifPresent(response -> hide());
            parent.show();
            music.setText("On");
            isMusicOn = false;
            mediaPlayer.stop();
            volumeChoice.setDisable(true);

        });

        image = new Button("Désactiver");

        // Choix Pack Texture :
        String directoryPath = "src/main/resources/textures";
        File directory = new File(directoryPath);
        File[] directories = directory.listFiles(File::isDirectory);
        ObservableList<String> items = FXCollections.observableArrayList();
        if (directories != null) {
            items.add("default");
            Arrays.stream(directories).forEach(file -> items.add(file.getName()));
        }
        ListView listView = new ListView<>(items);
        listView.getSelectionModel().selectFirst();
        listView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            PlateauStage.setTexturePackName(newValue.toString());
        });
        // Fin Choix Pack Texture

        moreMove.setOnAction(event -> {
            if (moreMove.isSelected()) {
                moreMove.setText("activé");
            } else {
                moreMove.setText("désactivé");
            
            }
        });

        volumeChoice = new Slider(0, 100, initialVolume);
        volumeChoice.setShowTickLabels(true);

        mediaPlayer = new MediaPlayer(new Media(new File(PATH + "song.mp3").toURI().toString()));
        mediaPlayer.setVolume(initialVolume);
        volumeChoice.setDisable(true);
        music = new Button("Off");
        music.setOnAction(event -> {
            if (isMusicOn) {
                music.setText("Off");
                isMusicOn = false;
                mediaPlayer.stop();
                volumeChoice.setDisable(true);
                
            } else {
                music.setText("On");
                volumeChoice.setDisable(false);
                isMusicOn = true;

                volumeChoice.valueProperty().addListener((observable, oldValue, newValue) -> {
                    int newVolume = newValue.intValue();
                    mediaPlayer.setVolume(newVolume / 100.0);
                    System.out.println(newVolume);
                });

                mediaPlayer.play();
            }
        });

        sizeTabX = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        sizeTabY = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        nameMonster = new TextField();
        nameHunter = new TextField();

        HBox buttonBox = createButtonBox(confirm, cancel);
        buttonBox.setSpacing(10);

        content.getChildren().addAll(
                createLabelAndNode("Partie personnalisée", buttonBox, TITLE),
                createLabelAndNode("Longueur du plateau", sizeTabX, SUBTITLE),
                createLabelAndNode("Hauteur du plateau", sizeTabY, SUBTITLE),
                createLabelAndNode("Nom du monstre", nameMonster, SUBTITLE),
                createLabelAndNode("Nom du chasseur", nameHunter, SUBTITLE),
                createLabelAndNode("Déplacement diagonal", moreMove, SUBTITLE),
                createNodeWithTitle("Musique", createButtonBox(music)),
                createNodeWithTitle("Volume", volumeChoice),
                createNodeWithTitle("Mode de jeu", listView),
                createNodeWithTitle("", buttonBox)
        );

        root.add(content, 0, 0);

        Scene scene = new Scene(root, 300, 600);
        setScene(scene);
    }

    private HBox createLabelAndNode(String labelText, Node node, int size) {
        Label label = createLabel(labelText, size);
        HBox container = new HBox(10);
        container.getChildren().addAll(label, node);
        return container;
    }

    private HBox createButtonBox(Button... buttons) {
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(buttons);
        return buttonBox;
    }

    private Label createLabel(String text, double fontSize) {
        Label label = new Label(text);
        label.setFont(new Font(fontSize));
        return label;
    }

    private VBox createNodeWithTitle(String title, Node node) {
        Label label = new Label(title);
        label.setFont(new Font(SUBTITLE));
        label.setPadding(new Insets(10, 0, 0, 0));

        VBox container = new VBox();
        container.getChildren().add(label);
        container.getChildren().add(node);

        return container;
    }
}
