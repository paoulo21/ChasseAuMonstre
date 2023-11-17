package main.javafx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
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
import main.java.Hunter;
import main.java.Monster;

import java.io.File;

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
    protected MediaPlayer media_player;

    private static final String PATH = "src/main/resources/sounds/";
    private static final String FILE_NAME = "test.mp3";
    private static final String AUDIO_PATH = PATH + FILE_NAME;
    private static final int TITLE = 20;
    private static final int SUBTITLE = 13;
    private static final int TEXT = 10;
    private ListView<String> list ;

    public Settings(Menu parent) {
        initialize(parent);
    }

    private void playHitSound() {
        System.out.println();
        try {
            Media media = new Media(new File(AUDIO_PATH).toURI().toString());

            if (media_player != null) {
                media_player.stop();
                media_player.dispose();
            }

            media_player = new MediaPlayer(media);
            media_player.play();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la lecture du fichier audio");
        }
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
        playHitSound();
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(), sizeTabX.getValue(), new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
            hide();
            parent.hide();
        });

        cancel = new Button("Annuler");
        youSure = new Alert(Alert.AlertType.INFORMATION, "Vos préférences seront sauvegardées jusqu'à la fermeture du jeu.");
        youSure.setTitle("Retour");
        youSure.setHeaderText("Retour au menu principal");
        cancel.setOnAction(event -> {
            youSure.showAndWait().filter(response -> response == youSure.getButtonTypes().get(0)).ifPresent(response -> hide());
            parent.show();
        });
        list = new ListView<>();
        ObservableList<String> items =FXCollections.observableArrayList ("Default", "Cuphead", "Undertale");
        list.setItems(items);

        image = new Button("Désactiver");
        image.setOnAction(event -> {
            if (!isImageOn) {
                isImageOn = true;
                image.setText("Activer");
                items.forEach(item -> {
                    switch (item.toLowerCase()) {
                    case "undertale":
                        MonsterView.setTexture("undertale");
                        HunterView.setTexture("undertale");
                        break;
                    case "cuphead":
                        //MonsterView.setTexture("cuphead");
                        HunterView.setTexture("cuphead");
                        break;
                    default:
                        //MonsterView.setTexture("default");
                        HunterView.setTexture("/default/");
                }
                });
                

            } else {
                isImageOn = false;
                image.setText("Désactiver");
            }
        });

        music = new Button("On");
        music.setOnAction(event -> {
            if (isMusicOn) {
                isMusicOn = false;
                music.setText("Off");
                if (media_player != null) {
                    Media media = media_player.getMedia();
                    media_player.stop();
                } else {
                    System.err.println("Le lecteur multimédia n'est pas initialisé.");
                }
                media_player.stop();
            } else {
                isMusicOn = true;
                music.setText("On");
                playHitSound();
                System.out.println("Chemin du fichier audio : " + media_player.getMedia().getSource());
            }
        });

        sizeTabX = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        sizeTabY = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        nameMonster = new TextField();
        nameHunter = new TextField();

        HBox buttonBox = createButtonBox(confirm, cancel);
        buttonBox.setSpacing(10);  // Espacement entre les boutons

        content.getChildren().addAll(
            createLabel("Partie personalisée", TITLE),
            createLabelAndNode("Longueur du plateau", sizeTabX, SUBTITLE),
            createLabelAndNode("Hauteur du plateau", sizeTabY, SUBTITLE),
            createLabelAndNode("Nom du monstre", nameMonster, SUBTITLE),
            createLabelAndNode("Nom du chasseur", nameHunter, SUBTITLE),
            createNodeWithTitle("Musique", createButtonBox(music)),
            createNodeWithTitle("Image", createButtonBox(image)),
            createNodeWithTitle("Mode de jeu", list),
            createNodeWithTitle("", buttonBox)

        );

        root.add(content, 0, 0);

        Scene scene = new Scene(root, 300, 600);
        setScene(scene);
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

    private HBox createLabelAndNode(String labelText, Node node, int size) {
        Label label = createLabel(labelText, size);
        HBox container = new HBox(10);  // Espacement horizontal entre le label et le nœud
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

    private TextField createTextField(String promptText) {
        TextField textField = new TextField();
        textField.setPromptText(promptText);
        textField.setPrefWidth(200);
        return textField;
    }
}
