package main.javafx.visual;

import java.io.File;
import java.util.Arrays;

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
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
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
import main.java.strategy.HunterStrategy;
import main.javafx.party.PlateauStage;

public class Settings extends Stage {

    private Spinner<Integer> sizeTabX;
    private Spinner<Integer> sizeTabY;
    private Slider percentWall;
    private TextField nameMonster;
    private TextField nameHunter;
    private boolean isMusicOn;
    private boolean isBotOnMonster;
    private boolean isBotOnHunter;
    private boolean isWallactive;
    private MediaPlayer mediaPlayer;
    private Slider volumeChoice ;
    public static final CheckBox MORE_MOVE = new CheckBox("désactivé");
    private static final String PATH_SONG = "src/main/resources/sounds/";
    private static final String PATH_TEXTURE = "src/main/resources/textures/";
    private static final String OFF = "Désactivé";
    private static final String ON = "Activé";
    private static final String BOT = "Ordinateur";
    private static final int TITLE = 20;
    private static final int SUBTITLE = 13;
    private static final int DEFAULT_SIZE = 10;
    private static final int DEFAULT_WALL = 30;
    private int initialVolume = 50;

    private HBox createLabelAndNode(String labelText, Node node, int size) {
        Label label = createLabel(labelText, size);

        HBox container = new HBox(DEFAULT_SIZE);
        container.getChildren().addAll(label, node);
        return container;
    }

    private HBox createButtonBox(Button... buttons) {
        HBox buttonBox = new HBox(DEFAULT_SIZE);
        buttonBox.getChildren().addAll(buttons);
        return buttonBox;
    }

    private HBox createRadioBox(RadioButton... radioButtons) {
        HBox radioBox = new HBox(DEFAULT_SIZE);
        radioBox.getChildren().addAll(radioButtons);
        return radioBox;
    }

    private Label createLabel(String text, double fontSize) {
        Label label = new Label(text);
        label.setFont(new Font(fontSize));
        return label;
    }

    private VBox createNodeWithTitle(String title, Node node) {
        Label label = new Label(title);
        label.setFont(new Font(SUBTITLE));
        label.setPadding(new Insets(DEFAULT_SIZE, 0, 0, 0));

        VBox container = new VBox();
        container.getChildren().add(label);
        container.getChildren().add(node);

        return container;
    }

    public void initialize(Menu parent) {
        initModality(Modality.WINDOW_MODAL);
        initOwner(parent);
        setTitle("Parametres");
        setResizable(false);

        GridPane root = new GridPane();
        root.setVgap(10);
        root.setHgap(10);
        root.setPadding(new Insets(DEFAULT_SIZE));

        VBox content = new VBox();
        content.setSpacing(5);

        Spinner<Integer> fog = new Spinner<>(0,5,0);

        Button confirm = new Button("Confirmer");
        confirm.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        confirm.setOnAction(event -> {
            parent.game = new Game(sizeTabY.getValue(), sizeTabX.getValue(), new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
            if (isBotOnMonster) {
                parent.game.setMonsterAI(true);
                parent.game.initializeBoard();
                parent.game.getMonster().getMonsterStrategy().g = parent.game;
                parent.game.getMonster().getMonsterStrategy().initParcoursInter();
            }if (isBotOnHunter) {
                parent.game.setHunterAI(true);
                parent.game.getHunter().setHunterStrategy(new HunterStrategy(parent.game.getSizeX(), parent.game.getSizeY()));
            }
            parent.game.setFog(fog.getValue());
            hide();
            parent.playParty();
        });

        Button music = new Button(OFF);
        music.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        music.setOnAction(event -> {
            if (isMusicOn) {
                music.setText(OFF);
                isMusicOn = false;
                mediaPlayer.stop();
                volumeChoice.setDisable(true);
            } else {
                music.setText(ON);
                volumeChoice.setDisable(false);
                isMusicOn = true;
                volumeChoice.valueProperty().addListener((observable, oldValue, newValue) -> {
                    int newVolume = newValue.intValue();
                    mediaPlayer.setVolume(newVolume / 100.0);
                });
                mediaPlayer.play();
            }
        });

        Alert notYet = new Alert(Alert.AlertType.INFORMATION, "Fonctionnalité pas encore implémentée.");

        Button login = new Button("Se connecter");
        login.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        login.setOnAction(event -> { 
            notYet.setHeaderText("Dans une prochaine version :)");
            notYet.setTitle("Non fonctionnel");
            notYet.showAndWait(); 
        });

        CheckBox botMonster = new CheckBox(BOT);
        botMonster.setOnAction(event -> {
            isBotOnMonster = !isBotOnMonster;
        }
        );
        CheckBox botHunter = new CheckBox(BOT);
        botHunter.setOnAction(event -> {
            isBotOnHunter = !isBotOnHunter;
        });
        percentWall = new Slider(0, 70,0);

        percentWall.setShowTickLabels(true);
        percentWall.setShowTickMarks(true);

        percentWall.setOnMouseClicked(e->{
            Game.setProba((int)percentWall.getValue());
            System.out.println(percentWall.getValue());
        });
        Button wallActive = new Button(ON);
        wallActive.setOnAction(event -> {
            if (isWallactive) {
                wallActive.setText(ON);
                percentWall.setDisable(false);
                
            } else {
                wallActive.setText(OFF);
                percentWall.setMajorTickUnit(DEFAULT_WALL);
                percentWall.setDisable(true);
            }
        });

        Alert youSure = new Alert(Alert.AlertType.INFORMATION, "Préférences seront sauvegardées jusqu'à fermeture du jeu.");
        youSure.initModality(Modality.APPLICATION_MODAL);
        youSure.setTitle("Retour au menu principal ?");
        youSure.setHeaderText("Retourner au menu principal");
        youSure.getButtonTypes().setAll(new ButtonType("Oui"), new ButtonType("Non"));
        
        Button cancel = new Button("Annuler");
        cancel.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        cancel.setOnAction(event -> {
            youSure.showAndWait().filter(response -> response == youSure.getButtonTypes().get(0)).ifPresent(response -> hide());
            parent.show();
            music.setText(ON);
            isMusicOn = false;
            mediaPlayer.stop();
            volumeChoice.setDisable(true);

        });

        ToggleGroup group = new ToggleGroup();
        RadioButton easy = new RadioButton("Facile");
        easy.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        RadioButton medium = new RadioButton("Moyen");
        medium.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        RadioButton hard = new RadioButton("Difficile");
        hard.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        easy.setToggleGroup(group);
        medium.setToggleGroup(group);
        hard.setToggleGroup(group);

        /*ToggleGroup groupFog = new ToggleGroup();
        RadioButton fog = new RadioButton("activé");
        RadioButton noFog = new RadioButton("desactivé");
        fog.setToggleGroup(groupFog);
        fog.setOnMouseClicked(e -> {
            parent.game
        });
        noFog.setToggleGroup(groupFog);*/

        // Choix Pack Texture :
        File directory = new File(PATH_TEXTURE);
        File[] directories = directory.listFiles(File::isDirectory);
        ObservableList<String> items = FXCollections.observableArrayList();
        if (directories != null) {
            items.add("Couleur");
            Arrays.stream(directories).forEach(file -> items.add(file.getName()));
        }
        ListView listView = new ListView<>(items);
        listView.getSelectionModel().selectFirst();
        listView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            PlateauStage.setTexturePackName(newValue.toString());
        });
        // Fin Choix Pack Texture

        MORE_MOVE.setOnAction(event -> {
            if (MORE_MOVE.isSelected()) {
                MORE_MOVE.setText(ON);
                Game.setExtraMove();
            } else {
                MORE_MOVE.setText(OFF);
                Game.setExtraMove();
            }
        });

        volumeChoice = new Slider(0, 100, initialVolume);
        volumeChoice.setDisable(true);
        volumeChoice.setShowTickLabels(true);
        volumeChoice.setShowTickMarks(true);
        volumeChoice.setMajorTickUnit(initialVolume);

        try{
            mediaPlayer = new MediaPlayer(new Media(new File(PATH_SONG + "song.mp3").toURI().toString()));
            mediaPlayer.setVolume(2);
        }catch(Exception e){
            System.out.println("Erreur lors de la lecture du fichier audio, vérifier vos fichier de configuration.json : " + e.getMessage());
        }

        sizeTabX = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        sizeTabY = new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
        nameMonster = new TextField();
        nameHunter = new TextField();

        HBox buttonBox = createButtonBox(confirm, cancel);
        buttonBox.setSpacing(10);

        content.getChildren().addAll(
            createLabelAndNode("Partie personnalisée", buttonBox, TITLE),
            createNodeWithTitle("Connexion", login),
            createLabelAndNode("Longueur plateau", sizeTabX, SUBTITLE),
            createLabelAndNode("Hauteur plateau", sizeTabY, SUBTITLE),
            createLabelAndNode("Pourcentage murs", percentWall, SUBTITLE),
            createLabelAndNode("", botMonster, SUBTITLE),
            createLabelAndNode("Nom monstre", nameMonster, SUBTITLE),
            createLabelAndNode("", botHunter, SUBTITLE),
            createLabelAndNode("Nom chasseur", nameHunter, SUBTITLE),
            createNodeWithTitle("Niveau Ordi", createRadioBox(easy, medium, hard)),
            createNodeWithTitle("Brouillard", fog),
            createLabelAndNode("Déplacement diagonal", MORE_MOVE, SUBTITLE),
            createNodeWithTitle("Musique", createButtonBox(music)),
            createNodeWithTitle("Volume", volumeChoice),
            createNodeWithTitle("Mode de jeu", listView),
            createNodeWithTitle("", buttonBox)
        );

        root.add(content, 0, 0);

        Scene scene = new Scene(root, 300, 800);
        setScene(scene);
    }

    public Settings(Menu parent) {
        initialize(parent);
    }

}
