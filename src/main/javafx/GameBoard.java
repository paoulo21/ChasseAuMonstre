package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.java.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
/**
 * <p>Classe créant le plateau de jeu</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class GameBoard extends Application implements Observer {
    private int tailleX;
    private int tailleY;
    protected GridPane grid;
    public static final int TAILLE_DEFAUT = 10;
    public static final int TAILLE_MIN = 5;
    public static final int TAILLE_MAX = 20;
    protected Game game;
    protected TreeMap<Coordinate, Cell> gameTreeMap = new TreeMap<>();

    
    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public GameBoard(Game game){
        this.tailleX = game.getSizeX();
        this.tailleY = game.getSizeY();
        this.gameTreeMap = game.getGameTreeMap();
        this.game.initializeBoard();
        this.game = game;
    }
    /**
     * Constructeur avec des parametres de taille du plateau
     * @param x
     * @param y
     */
    public GameBoard(int x,int y) {
        this.tailleX = x;
        this.tailleY = y;
    }

    /**
     * Constructeur par défaut
     */
    public GameBoard() {
        this(TAILLE_DEFAUT,TAILLE_DEFAUT);
        Game g = new Game();
        g.initializeBoard();
        this.gameTreeMap = g.getGameTreeMap();
    }
    /**
     * Fonction instanciant la grille de jeu affichant la fenetre
     */
    public void initializePlateau(String name ) {
        this.grid = createGrid(tailleX,tailleY);
        // Crée la scène
        Scene scene = new Scene(this.grid);
        Stage primaryStage = new Stage();
        primaryStage.setScene(scene);
        primaryStage.setTitle(name);

        // Agrandir la fenêtre en spécifiant une taille minimale
        primaryStage.setMinWidth(400); // Changer la largeur minimale
        primaryStage.setMinHeight(475); // Changer la hauteur minimale
        primaryStage.setMaxWidth(900);
        primaryStage.setMaxHeight(900);

        primaryStage.show();
    }
    /**
     * Fonction créant la grille de jeu a la taille demandé
     * @param x
     * @param  y
     */
    private GridPane createGrid(int x,int y) {
        this.grid = new GridPane();
        this.grid.setHgap(0);
        this.grid.setVgap(0);
        double tailleRec = 700.0 / x;

        for (int ligne = 0; ligne < x ; ligne++) {
            for (int colonne = 0; colonne < y ; colonne++) {
                createRectangle(this.grid, tailleRec, ligne, colonne);
            }
        }
        return this.grid;
    }
    /**
     * Fonction créant un rectangle a la taille et l'emplacement demandé
     * @param grid la grille de jeu
     * @param tailleRec la taille du rectangle souhaité
     * @param col la colonne
     * @param row la ligne
     */
    private void createRectangle(GridPane grid, double tailleRec, int row, int col) {
        Coordinate coordinate = new Coordinate(row , col);
        //Cell cell = jeuTreeMap.get(coordinate);
    
        Rectangle rectangle = new Rectangle(tailleRec, tailleRec);
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.WHITE);
        
        StackPane sp = new StackPane();
        sp.getChildren().addAll(rectangle, new Text());
        this.grid.add(sp, col, row);
    
        sp.setOnMouseClicked(e -> {
            handleCellClick(row, col);
        });
    }

    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     */
    protected void handleCellClick(int row, int col) {
        System.out.println("Clicked at row " + row + ", col " + col);
    }
    /**
     * Fonction modifiant le type d'une cell
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     * @param ci le type de la cell
     */
    protected void setRecValue(int row, int col, CellInfo ci) {
        Coordinate coordinate = new Coordinate(row, col);
        if (gameTreeMap.get(coordinate) != null) {
            gameTreeMap.get(coordinate).setInfoCell(ci);
            setRecColor(row, col, ci == CellInfo.EMPTY ? Color.WHITE : Color.RED);
        }
    }
    /**
     * Fonction modifiant la couleur d'une cell selon son type
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     * @param newColor la nouvelle couleur de la cell
     */
    protected void setRecColor(int row, int col, Color newColor) {
        for (int i = 0; i < this.grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(this.grid.getChildren().get(i)) == row && GridPane.getColumnIndex(this.grid.getChildren().get(i)) == col
                    && this.grid.getChildren().get(i) instanceof StackPane stackPane) {
                ((Rectangle) stackPane.getChildren().get(0)).setFill(newColor);
            }
        }
    }
    /**
     * Fonction révelant le type d'une cell
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     */
    protected void afficheCase(int row, int col){
        for (int i = 0; i < this.grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(this.grid.getChildren().get(i)) == row && GridPane.getColumnIndex(this.grid.getChildren().get(i)) == col && this.grid.getChildren().get(i) instanceof StackPane stackPane) {
            	((Text)stackPane.getChildren().get(1)).setText(gameTreeMap.get(new Coordinate(row,col)).toString());
            }
        }
    }
    /**
     * Fonction récupérant la couleur d'une cell
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     * @return la couleur de la cell ou null si la cell n'existe pas
     */
    public Color getColor(int row, int col) {
        for (Node node : this.grid.getChildren()) {
            if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col && node instanceof StackPane stackPane) {
                return (Color) ((Rectangle) stackPane.getChildren().get(0)).getFill();
            }
        }
        return null; 
    }
    /**
     * Fonction vérifiant si une cell est disponible (couleur verte)
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     */
    protected boolean isGreenCell(int row, int col) {
        Coordinate coordinate = new Coordinate(row, col);
        Cell cell = gameTreeMap.get(coordinate);
        return cell != null && cell.getInfoCell() == CellInfo.EMPTY;
    }

    /**
     * 
     * @return taille taille X du Plateau
     */
    public int getTailleX() {
        return this.tailleX;
    }

    /**
     * 
     * @return taille taille Y du Plateau
     */
    public int getTailleY() {
        return this.tailleY;
    }


    /**
     * affiche une parge Pop up
     * @param message les message qui va s'afficher sur la page
     */
    protected void showPopup(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(this.grid.getScene().getWindow()); // Assure que la fenêtre pop-up est liée à la scène principale
        Stage popupStage = (Stage) alert.getDialogPane().getScene().getWindow();
        alert.showAndWait();
    }

    @Override
    public void start(Stage arg0) throws Exception {
        initializePlateau("Plateau");
    }

    @Override
    public void update(Subject subj) {

    }

    @Override
    public void update(Subject subj, Object data) {
        this.gameTreeMap = (TreeMap<Coordinate, Cell>) data;
    }
}
