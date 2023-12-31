package main.javafx.visual;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import main.java.Game;
import main.javafx.party.PlayTurn;

public class Menu extends Stage {
    public static final String PATH = "src/main/resources/font/";
    public static final String DEFAULT_FONT = "little-pixel.TTF";
    public static final int DEFAULT_FONT_SIZE = 10;
    public static Game game = new Game();
    private PlayTurn pt;

    public static Font loadFont(String name, int size) {
        try {
            return Font.loadFont(new FileInputStream(PATH + name), size);
        }catch(FileNotFoundException e) {
            System.out.println(e.getMessage() +": La police " + name + " est introuvable." + "\nChargement de la police par défaut : " + DEFAULT_FONT + "");
            try {
                return Font.loadFont(new FileInputStream(PATH + DEFAULT_FONT), size);
            } catch(FileNotFoundException e2) {
                System.out.println(e2.getMessage()+"\nPolice par défaut" + DEFAULT_FONT + "introuvable." + "\nChargement de la police par défaut de Java");
            }
        }
        return Font.font(null, size);
    }

    public Menu(PlayTurn pt) {
        initialize();
        this.pt = pt;
    }

    /**
     * Initilise la page du menu
     */
    public void initialize() {
        setTitle("CHASSE AU MONSTRE");
        setResizable(false);

        VBox content = new VBox();
        content.setSpacing(15);
        content.setAlignment(Pos.CENTER);

        Button play = new Button("Partie par défaut");
        play.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        play.setOnAction(event -> playParty());

        Settings set = new Settings(this);
        Button settings = new Button("Partie personnalisée");
        settings.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        settings.setOnAction(event -> set.showAndWait());

        Button rules = new Button("Règles du jeu");
        rules.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        rules.setOnAction(e->new PopUp(readFile("src/main/resources/rules.txt")));

        Button credits = new Button("Crédits");
        credits.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        credits.setOnAction(e->new PopUp(readFile("src/main/resources/credits.txt")));

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment quitter le jeu ?");
        
        Button exit = new Button("Quitter");
        exit.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        exit.setOnAction(event -> confirm.showAndWait().filter(response -> response == confirm.getButtonTypes().get(0)).ifPresent(response -> System.exit(0)));
        
 
        
        Label title = new Label("Chasse au monstre");
        title.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE*2));
        
        content.getChildren().addAll(
            title,
            play,
            settings,
            rules,
            credits,
            exit
        );

        Scene scene = new Scene(content, 300, 300);
        setScene(scene);
    }

    public void playParty() {
        hide();
        pt.startGameFromMenu();
    }

    /**
     * Recupere le contenu d'un fichier texte
     * @param filePath chemin vers le fichier texte
     * @return le contenu du fichier
     */
    private Label readFile(String filePath) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        Label label = new Label(content.toString());
        label.setFont(loadFont("invalidfont.ttf",DEFAULT_FONT_SIZE));
        label.setWrapText(true);
        return label;
    }

    public static Game getGame() {
        return game;
    }

    public static void setGame(Game game) {
        Menu.game = game;
    }
}
