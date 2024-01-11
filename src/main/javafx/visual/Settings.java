package main.javafx.visual;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    private Spinner<Integer> sizeTabX =new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
    private Spinner<Integer> sizeTabY =new Spinner<>(PlateauStage.getSizeMin(), PlateauStage.getSizeMax(), PlateauStage.getSizeDefaut());
    private Slider percentWall = new Slider(0, 50,25);
    private TextField nameMonster = new TextField();
    private TextField nameHunter = new TextField();
    private boolean isMusicOn;
    private boolean isBotOnMonster;
    private boolean isBotOnHunter;
    private boolean isWallactive = false;
    private MediaPlayer mediaPlayer;
    private CheckBox botMonster = new CheckBox();
    private CheckBox botHunter = new CheckBox();
    private Spinner<Integer> fog = new Spinner<>(0,5,0);
    private static final String PATH_TEXTURE = "src/main/resources/textures";
    private static final String OFF = "Désactivé";
    private static final String ON = "Activé";
    public static final CheckBox MORE_MOVE = new CheckBox();
    private static final int TITLE = 18;
    private static final int DEFAULT_SIZE = 8;
    private static final int DEFAULT_WALL = 25;
    private static final Label NONE_LABEL = new Label("");
    private int initialVolume = 50;
    private Slider volumeChoice = new Slider(0, 100, initialVolume);
    private RadioButton easy = new RadioButton("Facile");
    private RadioButton medium = new RadioButton("Moyen");
    private RadioButton hard = new RadioButton("Difficile");
    private ToggleGroup level = new ToggleGroup();
    private ButtonType yes = new ButtonType("Oui");
    private ButtonType no = new ButtonType("Non");
    private ButtonType ok = new ButtonType("Ok");
    private ButtonType cancelPopup = new ButtonType("Annuler");
    private String font = "invalidfont.ttf";
    private Button music = new Button(OFF);
    private File directory = new File(PATH_TEXTURE);
    private Button wallActive = new Button(ON);
    private File selectedFile;
    private Button save;

    private HBox createLabelAndNode(Label labelText, Node node, int size) {
        Label label = createLabel(labelText, size);
        labelText.setFont(Menu.loadFont(font, size));

        HBox container = new HBox(DEFAULT_SIZE);
        container.getChildren().addAll(label, node);
        return container;
    }

    private HBox createButtonBox(Button... buttons) {
        HBox buttonBox = new HBox(DEFAULT_SIZE);
        for (Button button : buttons) {
            button.setFont(Menu.loadFont(font, DEFAULT_SIZE));
        }
        buttonBox.getChildren().addAll(buttons);
        return buttonBox;
    }

    private HBox createRadioBox(RadioButton... radioButtons) {
        HBox radioBox = new HBox(DEFAULT_SIZE);
        for (RadioButton radioButton : radioButtons) {
            radioButton.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        }
        radioBox.getChildren().addAll(radioButtons);
        return radioBox;
    }

    private Label createLabel(Label text, int fontSize) {
        text.setFont(Menu.loadFont(font, fontSize));
        return text;
    }

    private VBox createNodeWithTitle(Label title, Node node) {
        title.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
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
                    parent.game.setPredefined(true);
                } catch (InvalidCoordinateException e) {
                    e.printStackTrace();
                    System.out.println("Err");
                }       
            }else{
                parent.game = new Game(sizeTabY.getValue(), sizeTabX.getValue(), new Monster(nameMonster.getText()), new Hunter(nameHunter.getText()));
            }
            if (isBotOnMonster) {
                parent.game.setMonsterAI(true);
                parent.game.initializeBoard();
                Game.setExtraMove(true);
            }
            if (isBotOnHunter) {
                parent.game.setHunterAI(true);
                parent.game.getHunter().setHunterStrategy(new HunterStrategy(parent.game.getSizeX(), parent.game.getSizeY()));
            }

            parent.game.setFog(fog.getValue());
            hide();
            parent.playParty();
        });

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
        Label chooseMapTexteLabel = new Label("Importer une Map");
        Button chooseMapTexteButton = new Button("Chosir la Map");
        chooseMapTexteButton.setOnAction(e-> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Sélectionnez un fichier texte");
            FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Fichiers texte (*.txt)", "*.txt");
            fileChooser.getExtensionFilters().add(extFilter);
            selectedFile = fileChooser.showOpenDialog(this);
        }); 
            
        botMonster.setOnAction(event -> {
            isBotOnMonster = !isBotOnMonster;
        }
        );
        botHunter.setOnAction(event -> {
            isBotOnHunter = !isBotOnHunter;
        });

        percentWall.setShowTickLabels(true);
        percentWall.setShowTickMarks(true);
        percentWall.setMajorTickUnit(10);
        percentWall.setOnMouseReleased(e->{
            Game.setProba((int)percentWall.getValue());
            System.out.println((int)percentWall.getValue());
        });
        wallActive.setOnAction(event -> {
            if (isWallactive) {
                wallActive.setText(ON);
                percentWall.setDisable(false);
                isWallactive = !isWallactive;
                
            } else {
                wallActive.setText(OFF);
                percentWall.setDisable(true);
                percentWall.setValue(0);
                isWallactive = !isWallactive;
            }
        });

        Alert youSure = new Alert(Alert.AlertType.INFORMATION, "Vos préférences seront sauvegardées jusqu'à fermeture du jeu.\nUne fois le jeu férmé, vos parametres seront perdus.");
        youSure.initModality(Modality.APPLICATION_MODAL);
        youSure.setTitle("Retour au menu principal");
        youSure.setHeaderText("Retourner au menu principal ?");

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
        
        easy.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        medium.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        hard.setFont(Menu.loadFont(Menu.DEFAULT_FONT, Menu.DEFAULT_FONT_SIZE));
        easy.setToggleGroup(level);
        medium.setToggleGroup(level);
        hard.setToggleGroup(level);

        // Choix Pack Texture :
        File[] directories = directory.listFiles(File::isDirectory);
        ObservableList<String> items = FXCollections.observableArrayList();
        if (directories != null) {
            items.add("Couleur");
            Arrays.stream(directories).forEach(file -> items.add(file.getName()));
        }
        ListView<String> listView = new ListView<>(items);
        listView.getSelectionModel().selectFirst();
        listView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            PlateauStage.setTexturePackName(newValue);
        });
        // Fin Choix Pack Texture

        MORE_MOVE.setOnAction(event -> {
            if (MORE_MOVE.isSelected()) {
                Game.setExtraMove(true);
            }else{
                Game.setExtraMove(false);
            }
        });

        Alert search = new Alert(Alert.AlertType.INFORMATION, "Veuillez entrer votre nom d'utilisateur :");
        search.getButtonTypes().setAll(ok, cancelPopup);
        Label connected = new Label("Aucun utilisateur connecté");

        save = new Button("Sauvegarder");
        save.setVisible(false);
        Button login = new Button("Se connecter");


        Button logout = new Button("Se déconnecter");
        logout.setVisible(false);

        login.setFont(Menu.loadFont(Menu.DEFAULT_FONT, DEFAULT_SIZE));
        login.setOnAction(event -> {
            List<String> listUser = new ArrayList<>();
            for (int i = 0; i < ReadWriteCSV.importCSV().size(); i++) {
                listUser.add(ReadWriteCSV.importCSV().get(i).getName().toLowerCase());
            }
            System.out.println(listUser);
        
            search.setHeaderText("Veuillez entrer votre nom d'utilisateur :");
            search.setTitle("Connexion");
            TextField username = new TextField();
            search.getDialogPane().setContent(username);
            username.setFont(Menu.loadFont(Menu.DEFAULT_FONT, DEFAULT_SIZE));
            search.showAndWait();
        
            String getUserName = username.getText().toLowerCase();
        
            if (getUserName.equals("")) {
                System.out.println("pas ok");
                Alert noName = new Alert(Alert.AlertType.INFORMATION, "Veuillez entrer un nom d'utilisateur valide");
                ButtonType okName = new ButtonType("Ok");
                noName.getButtonTypes().setAll(okName);
                noName.showAndWait();
            } else if (listUser.contains(getUserName)) {
                save.setVisible(true);
                logout.setVisible(true);
                sizeTabX.getValueFactory().setValue(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getSizeX());
                sizeTabY.getValueFactory().setValue(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getSizeY());
                percentWall.setValue(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getPurcentWall());
                MORE_MOVE.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).isMoreMove());
                botMonster.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).isMonsterBot());
                botHunter.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).isHunterBot());
                easy.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getLevel().equals("easy"));
                medium.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getLevel().equals("medium"));
                hard.setSelected(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getLevel().equals("hard"));
                fog.getValueFactory().setValue(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getFog());
                music.setText(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).isMusic() ? ON : OFF);
                volumeChoice.setValue(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getVolume());
                listView.getSelectionModel().select(ReadWriteCSV.importCSV().get(listUser.indexOf(getUserName)).getMode());
                if (getUserName.charAt(0) == 'h' || getUserName.charAt(0) == 'a' || getUserName.charAt(0) == 'e' || getUserName.charAt(0) == 'i' || getUserName.charAt(0) == 'o' || getUserName.charAt(0) == 'u' || getUserName.charAt(0) == 'y') {
                    connected.setText("Connecté en tant qu'" + getUserName);
                } else {
                    connected.setText("Connecté en tant que " + getUserName);
                }
                login.setText("Changer de compte");
                System.out.println("ok");
            } else {
                System.out.println("pas ok");
                Alert wantCreate = new Alert(Alert.AlertType.INFORMATION, "Voulez-vous créer un compte au nom de " + getUserName + " ?");
                wantCreate.getButtonTypes().setAll(yes, no);
                wantCreate.showAndWait().filter(response -> response == wantCreate.getButtonTypes().get(0)).ifPresent(response -> {
                    // À FAIRE : Enregistrer le nouveau joueur ici
                    // Puis exporter le nouveau joueur
                    String name = getUserName;
                    String sizeX = sizeTabX.getValueFactory().toString();
                    String sizeY = sizeTabY.getValueFactory().toString();
                    String purcentWall = percentWall.getValue() + "";
                    String moreMoves = MORE_MOVE.isSelected() + "";
                    String monsterBot = botHunter.isSelected() + "";
                    String hunterBot = botHunter.isSelected() + "";
                    String level;
                    if (medium.isSelected()) {
                        level = "medium";
                    } else if (hard.isSelected()) {
                        level = "hard";
                    }else{
                        level = "easy";
                    }
                    String fogs = fog.getValueFactory().toString();
                    String musicActivated = String.valueOf(isMusicOn);
                    String volume = String.valueOf(volumeChoice.getValue());
                    String mode = listView.getSelectionModel().getSelectedItem();
                    String[] player = {name, sizeX, sizeY, purcentWall, moreMoves, monsterBot, hunterBot, level, fogs, musicActivated, volume, mode};
                    ReadWriteCSV.editCsv(player);
                });
            }
        });

        logout.setFont(Menu.loadFont(Menu.DEFAULT_FONT, DEFAULT_SIZE));
        logout.setOnAction(event -> {
            save.setVisible(false);
            connected.setText("Aucun utilisateur connecté");
            login.setText("Se connecter");
            sizeTabX.getValueFactory().setValue(PlateauStage.getSizeDefaut());
            sizeTabY.getValueFactory().setValue(PlateauStage.getSizeDefaut());
            percentWall.setValue(DEFAULT_WALL);
            MORE_MOVE.setSelected(false);
            botMonster.setSelected(false);
            botHunter.setSelected(false);
            easy.setSelected(true);
            medium.setSelected(false);
            hard.setSelected(false);
            fog.getValueFactory().setValue(0);
            music.setText(OFF);
            volumeChoice.setValue(initialVolume);
            listView.getSelectionModel().selectFirst();
            logout.setVisible(false);
        });
        

        save.setFont(Menu.loadFont(Menu.DEFAULT_FONT, DEFAULT_SIZE));
        save.setOnAction(event -> {
            if(login.getText().equals("Se connecter")){
                save.setVisible(false);
                Alert noUser = new Alert(Alert.AlertType.INFORMATION, "Veuillez vous connecter pour sauvegarder vos paramètres");
                ButtonType okName = new ButtonType("Ok");
                noUser.getButtonTypes().setAll(okName);
                noUser.showAndWait();
            }else{
                save.setVisible(true);
                ReadWriteCSV.exportCSV(ReadWriteCSV.importCSV());
            }
        });

        volumeChoice.setDisable(true);
        volumeChoice.setShowTickLabels(true);
        volumeChoice.setShowTickMarks(true);
        volumeChoice.setMajorTickUnit(10);

        try{
            mediaPlayer = new MediaPlayer(new Media(new File(PATH_TEXTURE + PlateauStage.getTexturePackName()+ "song.mp3").toURI().toString()));
            System.out.println(PATH_TEXTURE + PlateauStage.getTexturePackName().toString());
            mediaPlayer.setVolume(2);
        }catch(Exception e){
            System.out.println("Erreur lors de la lecture du fichier audio, vérifier vos fichiers de configuration json : " + e.getMessage());
        }

        HBox buttonBox = createButtonBox(confirm, cancel);
        buttonBox.setSpacing(10);

        Label custom = new Label("Partie personnalisée");
        custom.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label connexion = new Label("Connexion");
        connexion.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label sizeXLabel = new Label("Longueur plateau");
        sizeXLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label sizeYLabel = new Label("Hauteur plateau");
        sizeYLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label percentWallLabel = new Label("Pourcentage murs");
        percentWallLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label nameMonsterLabel = new Label("Nom monstre");
        nameMonsterLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label nameHunterLabel = new Label("Nom chasseur");
        nameHunterLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label lvlBotLabel = new Label("Niveau Ordi");
        lvlBotLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label fogLabel = new Label("Brouillard");
        fogLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label moreMoveLabel = new Label("Déplacement diagonal");
        moreMoveLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label musicLabel = new Label("Musique");
        musicLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label volumeLabel = new Label("Volume");
        volumeLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label modeLabel = new Label("Mode de jeu");
        modeLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label monsterBotLabel = new Label("Ordinateur");
        monsterBotLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label hunterBotLabel = new Label("Ordinateur");
        hunterBotLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        Label wallActiveLabel = new Label("Murs");
        wallActiveLabel.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));
        connected.setFont(Menu.loadFont(font, Menu.DEFAULT_FONT_SIZE));

        HBox connexionBox = new HBox(DEFAULT_SIZE);
        connexionBox.getChildren().addAll(connected, login);

        content.getChildren().addAll(
            createLabelAndNode(custom, buttonBox, TITLE),
            connexionBox,
            createNodeWithTitle(NONE_LABEL, createButtonBox(login, save, logout)),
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
