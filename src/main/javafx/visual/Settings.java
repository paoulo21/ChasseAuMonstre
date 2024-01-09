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
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.java.Board;
import main.java.Game;
import main.java.actors.Hunter;
import main.java.actors.Monster;
import main.java.exception.InvalidCoordinateException;
import main.java.strategy.HunterStrategy;
import main.javafx.party.PlateauStage;
import main.javafx.party.ReadWriteCSV;

public class Settings extends Stage {

    private Spinner<Integer> sizeTabX;
    private Spinner<Integer> sizeTabY;
    private Slider percentWall;
    private TextField nameMonster;
    private TextField nameHunter;
    private boolean isMusicOn;
    private boolean isBotOnMonster;
    private boolean isBotOnHunter;
    private boolean isWallactive = false;
    private MediaPlayer mediaPlayer;
    private Slider volumeChoice ;
    private static final String PATH_SONG = "src/main/resources/sounds/";
    private static final String PATH_TEXTURE = "src/main/resources/textures/";
    private static final String OFF = "Désactivé";
    private static final String ON = "Activé";
    public static final CheckBox MORE_MOVE = new CheckBox();
    private static final int TITLE = 18;
    private static final int SUBTITLE = 13;
    private static final int DEFAULT_SIZE = 8;
    private static final int DEFAULT_WALL = 25;
    private static final Label NONE_LABEL = new Label("");
    private int initialVolume = 50;
    private File selectedFile;

    private HBox createLabelAndNode(Label labelText, Node node, int size) {
        Label label = createLabel(labelText, size);
        labelText.setFont(Menu.loadFont("invalidfont.ttf", size));

        HBox container = new HBox(DEFAULT_SIZE);
        container.getChildren().addAll(label, node);
        return container;
    }

    private HBox createButtonBox(Button... buttons) {
        HBox buttonBox = new HBox(DEFAULT_SIZE);
        for (Button button : buttons) {
            button.setFont(Menu.loadFont("invalidfont.ttf", DEFAULT_SIZE));
        }
        buttonBox.getChildren().addAll(buttons);
        return buttonBox;
    }

    private HBox createRadioBox(RadioButton... radioButtons) {
        HBox radioBox = new HBox(DEFAULT_SIZE);
        for (RadioButton radioButton : radioButtons) {
            radioButton.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        }
        radioBox.getChildren().addAll(radioButtons);
        return radioBox;
    }

    private Label createLabel(Label text, int fontSize) {
        text.setFont(Menu.loadFont("invalidfont.ttf", fontSize));
        return text;
    }

    private VBox createNodeWithTitle(Label title, Node node) {
        title.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        title.setPadding(new Insets(DEFAULT_SIZE, 0, 0, 0));

        VBox container = new VBox();
        container.getChildren().add(title);
        container.getChildren().add(node);

        return container;
    }

    public void initialize(Menu parent) {
        initModality(Modality.WINDOW_MODAL);
        initOwner(parent);
        setTitle("Parametres");
        setResizable(true);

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
            if (selectedFile != null) {
                try {
                    System.out.println("MISE EN PLACE DE LA MAP");
                    Board board = new Board(selectedFile.getAbsolutePath());
                    board.displayBoard();
                    parent.game = new Game(board,new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
                    new Board(selectedFile.getAbsolutePath()).displayBoard();
                } catch (InvalidCoordinateException e) {
                    e.printStackTrace();
                    System.out.println("ERRRRRRRRRRRRRRRREURRRRRRRRRRRRRRRR");
                }       
            }else{
                parent.game = new Game(sizeTabY.getValue(), sizeTabX.getValue(), new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
            }
            if (isBotOnMonster) {
                parent.game.setMonsterAI(true);
                parent.game.initializeBoard();
                Game.setExtraMove(true);
                // parent.game.getMonster().monsterStrategy = new MonsterStrategy(parent.game);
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
        login.setFont(Menu.loadFont(Menu.DEFAULT_FONT, DEFAULT_SIZE));
        login.setOnAction(event -> { 
            notYet.setHeaderText("Veuillez entrer votre nom d'utilisateur :");
            notYet.setTitle("Connexion");
            String nameAccount =ReadWriteCSV.importCSV().get(0).getName();
            TextField username = new TextField();
            notYet.getDialogPane().setContent(username);
            String getUserName = username.getText();

        });

        CheckBox botMonster = new CheckBox();
        botMonster.setOnAction(event -> {
            isBotOnMonster = !isBotOnMonster;
        }
        );
        CheckBox botHunter = new CheckBox();
        botHunter.setOnAction(event -> {
            isBotOnHunter = !isBotOnHunter;
        });

        percentWall = new Slider(0, 50,0);
        percentWall.setShowTickLabels(true);
        percentWall.setShowTickMarks(true);
        percentWall.setOnMouseReleased(e->{
            Game.setProba((int)percentWall.getValue());
        });
        Button wallActive = new Button(ON);
        wallActive.setOnAction(event -> {
            if (isWallactive) {
                wallActive.setText(ON);
                percentWall.setDisable(false);
                isWallactive = !isWallactive;
                
            } else {
                wallActive.setText(OFF);
                percentWall.setDisable(true);
                isWallactive = !isWallactive;
            }
        });

        Alert youSure = new Alert(Alert.AlertType.INFORMATION, "Vos préférences seront sauvegardées jusqu'à fermeture du jeu.");
        youSure.initModality(Modality.APPLICATION_MODAL);
        youSure.setTitle("Retour au menu principal");
        youSure.setHeaderText("Retourner au menu principal ?");
        ButtonType yes = new ButtonType("Oui");
        ButtonType no = new ButtonType("Non");
        youSure.getButtonTypes().setAll(yes, no);
        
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

        cancel = new Button("Annuler");
        cancel.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        cancel.setOnAction(event -> {
            youSure.showAndWait().filter(response -> response == youSure.getButtonTypes().get(0)).ifPresent(response -> hide());
            parent.show();
            music.setText(ON);
            isMusicOn = false;
            mediaPlayer.stop();
            volumeChoice.setDisable(true);

        });

        Label chooseMapTexteLabel = new Label("Choisir la label manuellement");
        Button chooseMapTexteButton = new Button("Ouvrir le gestionnaire de fichiers");
        chooseMapTexteButton.setOnAction(e -> {
            
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Sélectionnez un fichier texte");

            FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Fichiers texte (*.txt)", "*.txt");
            fileChooser.getExtensionFilters().add(extFilter);

            selectedFile = fileChooser.showOpenDialog(this);
            }
        );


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
                Game.setExtraMove(true);
            }else{
                Game.setExtraMove(false);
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

        Label custom = new Label("Partie personnalisée");
        custom.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label connexion = new Label("Connexion");
        connexion.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label sizeXLabel = new Label("Longueur plateau");
        sizeXLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label sizeYLabel = new Label("Hauteur plateau");
        sizeYLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label percentWallLabel = new Label("Pourcentage murs");
        percentWallLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label nameMonsterLabel = new Label("Nom monstre");
        nameMonsterLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label nameHunterLabel = new Label("Nom chasseur");
        nameHunterLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label lvlBotLabel = new Label("Niveau Ordi");
        lvlBotLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label fogLabel = new Label("Brouillard");
        fogLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label moreMoveLabel = new Label("Déplacement diagonal");
        moreMoveLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label musicLabel = new Label("Musique");
        musicLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label volumeLabel = new Label("Volume");
        volumeLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label modeLabel = new Label("Mode de jeu");
        modeLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label monsterBotLabel = new Label("Ordinateur");
        monsterBotLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label hunterBotLabel = new Label("Ordinateur");
        hunterBotLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));
        Label wallActiveLabel = new Label("Murs");
        wallActiveLabel.setFont(Menu.loadFont("invalidfont.ttf", Menu.DEFAULT_FONT_SIZE));

        content.getChildren().addAll(
            createLabelAndNode(custom, buttonBox, TITLE),
            createNodeWithTitle(connexion, login),
            createLabelAndNode(sizeXLabel, sizeTabX, DEFAULT_SIZE),
            createLabelAndNode(sizeYLabel, sizeTabY, DEFAULT_SIZE),
            createLabelAndNode(wallActiveLabel, wallActive, DEFAULT_SIZE),
            createLabelAndNode(percentWallLabel, percentWall, DEFAULT_SIZE),
            createLabelAndNode(monsterBotLabel, botMonster, DEFAULT_SIZE),
            createLabelAndNode(nameMonsterLabel, nameMonster, DEFAULT_SIZE),
            createLabelAndNode(hunterBotLabel, botHunter, DEFAULT_SIZE),
            createLabelAndNode(nameHunterLabel, nameHunter, DEFAULT_SIZE),
            createLabelAndNode(chooseMapTexteLabel,chooseMapTexteButton,DEFAULT_SIZE),
            createNodeWithTitle(lvlBotLabel, createRadioBox(easy, medium, hard)),
            createNodeWithTitle(fogLabel, fog),
            createLabelAndNode(moreMoveLabel, MORE_MOVE, DEFAULT_SIZE),
            createNodeWithTitle(musicLabel, createButtonBox(music)),
            createNodeWithTitle(volumeLabel, volumeChoice),
            createNodeWithTitle(modeLabel, listView),
            createNodeWithTitle(NONE_LABEL, buttonBox)
        );

        root.add(content, 0, 0);

        Scene scene = new Scene(root, 350, 950);
        setScene(scene);
    }

    public Settings(Menu parent) {
        initialize(parent);
    }

}
