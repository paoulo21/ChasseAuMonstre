package main.javafx.party;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import main.java.*;
import main.javafx.visual.Menu;

import java.io.File;
import java.util.TreeMap;

/**
 * <p>Classe créant le plateau de jeu</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class PlateauStage extends Stage implements Observer {
    /**
     * Attribut permettant de stocker le chemin vers les images
     */
    protected String texture;
    /**
     * La taille du plateau en X
     */
    private int sizeX;
    /**
     * La taille du plateau en Y
     */
    private int sizeY;
    /**
     * La grille de jeu
     */
    protected GridPane grid;
    /**
     * Constante de la taille du plateau par défaut
     */
    public static final int SIZE_DEFAUT = 10;
    /**
     * Constante de la taille minimale du plateau
     */
    public static final int SIZE_MIN = 5;
    /**
     * Constante de la taille maximale du plateau
     */
    public static final int SIZE_MAX = 20;
    /**
     * La partie
     */
    protected Game game;
    /**
     * Le plateau de jeu
     */
    protected TreeMap<Coordinate, Cell> gameTreeMap = new TreeMap<>();
    /**
     * Le bouton de changement de tou
     */
    protected Button buttonChangeTurn;
    /** la taille des case de jeu  */
    private double sizeRec;
    /** indique le tour  */
    public Label currentTurn;
    /** Le nom du texture pack */
    protected static String texturePackName;
    /** Le chemin du texture pack */
    protected static String pathPack;
    /** le chemin vers le dossier avec l'ensemble des texture pack */
    protected static final String PATH = "src/main/resources/textures/";
    /** permet de savoir si l'utiliserur souhaite des couleurs ou des images */
    protected static boolean isImage;
    
    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public PlateauStage(Game game){
        this.sizeX = game.getSizeX();
        this.sizeY = game.getSizeY();
        this.gameTreeMap = game.getGameTreeMap();
        this.game = game;
        //this.game.initializeBoard();
        this.initializePlateau("Plateau");
        setPathTexturePack();
    }
    /**
     * Constructeur avec des parametres de size du plateau
     * @param x
     * @param y
     */
    public PlateauStage(int x,int y) {
        this.sizeX = x;
        this.sizeY = y;
    }

    /**
     * Constructeur par défaut
     */
    public PlateauStage() {
        this(SIZE_DEFAUT,SIZE_DEFAUT);
        Game g = new Game();
        g.initializeBoard();
        this.gameTreeMap = g.getGameTreeMap();
    }

    public static int getSizeMin() {
        return SIZE_MIN;
    }

    public static int getSizeMax() {
        return SIZE_MAX;
    }

    public static int getSizeDefaut() {
        return SIZE_DEFAUT;
    }

    /**
     * Fonction instanciant la grille de jeu affichant la fenetre
     */
    public void initializePlateau(String name) {
        grid = createGrid(sizeX,sizeY);
        buttonChangeTurn = new Button("Finir son tour");
        buttonChangeTurn.setFont(Menu.loadFont("fontnotfound",Menu.DEFAULT_FONT_SIZE));
        buttonChangeTurn.setOnAction(event -> game.notifyTurnChange()); // Gestionnaire d'événements pour le bouton
        buttonChangeTurn.setVisible(false); // Le bouton est initialement invisible
        currentTurn = new Label("Tour 1");
        currentTurn.setFont(Menu.loadFont("fontnotfound",Menu.DEFAULT_FONT_SIZE));
        VBox buttonBox = new VBox(currentTurn,grid, buttonChangeTurn);
        buttonBox.setAlignment(Pos.CENTER);
        // Crée la scène
        Scene scene = new Scene(buttonBox);
        this.setScene(scene);
        super.setTitle(name);
    }
    /**
     * Fonction créant la grille de jeu a la taille demandé
     * @param x
     * @param  y
     */
    private GridPane createGrid(int x,int y) {
        grid = new GridPane();
        grid.setHgap(0);
        grid.setVgap(0);
        sizeRec = 700.0 / x;

        for (int l = 0; l < x ; l++) {
            for (int c = 0; c < y ; c++) {
                createRectangle(grid, sizeRec, l, c);
            }
        }
        return grid;
    }
    /**
     * Fonction créant un rectangle a la taille et l'emplacement demandé
     * @param grid
     * @param sizeRec
     * @param col
     * @param row
     */
    private void createRectangle(GridPane grid, double sizeRec, int row, int col) {
        Rectangle rectangle = new Rectangle(sizeRec, sizeRec);
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.WHITE);
        
        StackPane sp = new StackPane();
        sp.getChildren().addAll(rectangle, new Text());
        grid.add(sp, col, row);
        sp.setOnMouseClicked(e -> { handleCellClick(row, col); });
    }

    /**
     * Obtenir le chemin du TexturPack
     * @return
     */
    protected String getStringPathTexturePack() {
        return this.texture;
    }

    /**
     * Configure le chemin vers le TexturePack
     */
    protected void setPathTexturePack() {
        this.texture = PlateauStage.getPathTexturePack();
    }

    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row la ligne de la case
     * @param col la colonne de la case
     */
    protected void handleCellClick(int row, int col) {
        System.out.println("Clicked at row " + row + ", col " + col);
    }
    /**
     * Fonction modifiant le type d'une cell
     * @param row la ligne de la case
     * @param col la colonne de la case
     * @param ci le type de la case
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
     * @param row la ligne de la case
     * @param col la colonne de la case
     * @param newColor la nouvelle couleur de la case
     */
    protected void setRecColor(int row, int col, Color newColor) {
        for (int i = 0; i < grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col && grid.getChildren().get(i) instanceof StackPane stackPane) {
                ((Rectangle) stackPane.getChildren().get(0)).setFill(newColor);
            }
        }
    }
    protected void setRecImageBis(int row, int col, String imagePath) {
        for (int i = 0; i < grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col && grid.getChildren().get(i) instanceof StackPane stackPane) {
                File imageFile = new File(imagePath);
                Image image = new Image(imageFile.toURI().toString());
                ImagePattern imagePattern = new ImagePattern(image);
                ((Rectangle) stackPane.getChildren().get(0)).setFill(imagePattern);
                ((Rectangle) stackPane.getChildren().get(0)).setStroke(Color.BLACK);
            }
        }
    }


    /**
     * Fonction modifiant l'image d'une cell
     * @param row la ligne de la case
     * @param col la colonne de la case
     * @param imagePath le chemin de l'image
     */
    public void setRecImage(int row, int col, String imagePath) {
        // Récupère la cellule à la position spécifiée
        StackPane stackPane = getStackPane(row, col);

        if (stackPane != null) {
            File imageFile = new File(imagePath);
            stackPane.getChildren().clear();
            Rectangle rectangle = new Rectangle(sizeRec, sizeRec);
            rectangle.setStroke(Color.BLACK);
            Image image = new Image(imageFile.toURI().toString());
            ImagePattern imagePattern = new ImagePattern(image);
            rectangle.setFill(imagePattern);
            stackPane.getChildren().add(rectangle);
        }
    }

    /**
     * Permet d'affciher une case pour le chasseur 
     * @param row
     * @param col
     * @param imagePath
     */
    public void setRecImageHunter(int row, int col, String imagePath) {
        // Récupère la cellule à la position spécifiée
        StackPane stackPane = getStackPane(row, col);

        if (stackPane != null) {
            File imageFile = new File(imagePath);
            stackPane.getChildren().clear();
            Rectangle rectangle = new Rectangle(sizeRec, sizeRec);
            rectangle.setStroke(Color.BLACK);
            Image image = new Image(imageFile.toURI().toString());
            ImagePattern imagePattern = new ImagePattern(image);
            rectangle.setFill(imagePattern);
            if (game.getMonster().isPass(col,row)) {
                String tour = ("Turn " + game.getMonster().getTurnPassed(new Coordinate(row,col)));
                Text text = new Text(tour);
                stackPane.getChildren().addAll(rectangle, text);
            } else {
                stackPane.getChildren().add(rectangle);
            }
        }
    }

    /**
     * @param row la ligne de la case
     * @param col la colonne de la case
     * @return 
     */
    private StackPane getStackPane(int row, int col) {
        for (Node node : grid.getChildren()) {
            if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col && node instanceof StackPane) {
                return (StackPane) node;
            }
        }
        return null;
    }

    /**
     * Fonction révelant le type d'une cell
     * @param row la ligne de la case
     * @param col la colonne de la case
     */
    protected void showCase(int row, int col){
        Label label;
        for (int i = 0; i < grid.getChildren().size(); i++) {
            if ((GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col) && grid.getChildren().get(i) instanceof StackPane stackPane) {
                label = new Label(gameTreeMap.get(new Coordinate(row,col)).toString());
                ((Text)stackPane.getChildren().get(1)).setText(gameTreeMap.get(new Coordinate(col,row)).toString());
                if (game.getMonster().isPass(col,row))
                    ((Text)stackPane.getChildren().get(1)).setText("Turn " + game.getMonster().getTurnPassed(new Coordinate(row,col)));
                if (gameTreeMap.get(new Coordinate(col,row)).isExit())
                    ((Text)stackPane.getChildren().get(1)).setText("EMPTY");
            }
        }
    }

    /**
     * Fonction récupérant la couleur d'une cell
     * @param row la ligne de la case
     * @param col la colonne de la case
     * @return la couleur de la case
     * @throws Exception Renvoie la couleur noir en cas d'erreur
     */
    public Color getColor(int row, int col) throws Exception {
        Color result =null;
        try{
            for (Node node : grid.getChildren()) {
                if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col && node instanceof StackPane stackPane) {
                    result = (Color) ((Rectangle) stackPane.getChildren().get(0)).getFill();
                }
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
            result = Color.BLACK;
        }finally{
            return result;
        }
    }
    /**
     * Fonction vérifiant si une cell est disponible (couleur verte)
     * @param row la ligne de la case
     * @param col la colonne de la case
     */
    protected boolean isGreenCell(int row, int col) {
        Coordinate coordinate = new Coordinate(row, col);
        Cell cell = gameTreeMap.get(coordinate);
        return cell != null && cell.getInfoCell() == CellInfo.EMPTY;
    }

    /**
     * @return La taille X du Plateau
     */
    public int getSizeX() {
        return this.sizeX;
    }

    /**
     * @return La taille Y du Plateau
     */
    public int getSizeY() {
        return this.sizeY;
    }

    /**
     * Affiche une page Pop up
     * @param message les message qui va s'afficher sur la page
     * @see Alert
     */
    protected void showPopup(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(grid.getScene().getWindow()); // Assure que la fenêtre pop-up est liée à la scène principale
        alert.showAndWait();
    }

    @Override
    public void update(Subject subj) {
        currentTurn.setText("Tour "+ game.getTurn());
    }

    @Override
    public void update(Subject subj, Object data) {
        this.gameTreeMap = (TreeMap<Coordinate, Cell>) data;

    }

    /**
     * Permet d'obtenir le nom du texture pack
     * @return
     */
    public static String getTexturePackName(){
        return PlateauStage.texturePackName;
    }

    /**
     * Permet d'obtenir le chemin vers le texture pack
     * @return
     */
    public static String getPathTexturePack(){
        return PlateauStage.pathPack;
    }

    /**
     * Permet de savoir si l'utilisateur souhaite un textur pack ou des couleurs
     * @return
     */
    public static boolean getIsImg(){
        return PlateauStage.isImage;
    }

    /**
     * Permet de chosir le texture pack
     * @param texturePackName le nom du texture pack
     */
    public static void setTexturePackName(String texturePackName){
        System.out.println(texturePackName);
        PlateauStage.texturePackName = texturePackName;
        PlateauStage.isImage = setIsImg(texturePackName);
        System.out.println("les image sont : " + PlateauStage.getIsImg());
        PlateauStage.setPathTexturePack(texturePackName);
    }
    /**
     * Permet de configurer le chemin vers le texture pack
     * @param texturePackName le nom du texture pack
     */
    private static void setPathTexturePack(String pathTexturePack){
        PlateauStage.pathPack = PATH + getTexturePackName() + "/";
        System.out.println(pathPack);
    }

    /** permet de choisir entre les images et les couleurs */
    private static boolean setIsImg(String packName){
        return !packName.equals("default");
    }


}
