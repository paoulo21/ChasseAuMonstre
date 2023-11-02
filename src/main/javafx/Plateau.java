package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import main.java.Cell;
import main.java.CellEvent;
import main.java.Coordinate;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;

public class Plateau extends Application {
    int taille;
    protected GridPane grid;
    public static final int TAILLE_DEFAUT = 10;
    public static final int TAILLE_MIN = 5;
    public static final int TAILLE_MAX = 20;

    protected TreeMap<Coordinate, Cell> jeuTreeMap = new TreeMap<>();

    List<Character> typeCell = new ArrayList<Character>(Cell.TOCELLINFO.keySet());

    public Plateau(TreeMap<Coordinate, Cell> jeuTreeMap){
        this.jeuTreeMap = jeuTreeMap;
        this.taille = jeuTreeMap.size();
        
    }
    public Plateau(int taille) {
        this.taille = taille;
    }

    public Plateau() {
        this(TAILLE_DEFAUT);
        this.jeuTreeMap = new TreeMap<>();
    }

    public void initializePlateau() {
        grid = createGrid(taille);
        // Crée la scène
        Scene scene = new Scene(grid);
        Stage primaryStage = new Stage();
        primaryStage.setScene(scene);
        primaryStage.setTitle("Plateau de jeu");

        // Agrandir la fenêtre en spécifiant une taille minimale
        primaryStage.setMinWidth(400); // Changer la largeur minimale
        primaryStage.setMinHeight(475); // Changer la hauteur minimale
        primaryStage.setMaxWidth(900);
        primaryStage.setMaxHeight(900);

        primaryStage.show();
    }

    private GridPane createGrid(int taille) {
        grid = new GridPane();
        grid.setHgap(0);
        grid.setVgap(0);
        double tailleRec = 700.0 / taille;

        for (int ligne = 0; ligne < taille ; ligne++) {
            for (int colonne = 0; colonne < taille ; colonne++) {
                createRectangle(grid, tailleRec, ligne, colonne);
            }
        }
        return grid;
    }

    private void createRectangle(GridPane grid, double tailleRec, int row, int col) {
        Coordinate coordinate = new Coordinate(row , col);
        Cell cell = jeuTreeMap.get(coordinate);
    
        Rectangle rectangle = new Rectangle(tailleRec, tailleRec);
        Random r = new Random();
        
        int randomValue = r.nextInt(100);
    
        if (randomValue < 10) { 
            jeuTreeMap.put(coordinate, new Cell(coordinate, typeCell.get(1)));
        } else {
            jeuTreeMap.put(coordinate, new Cell(coordinate, typeCell.get(0)));
        }
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.WHITE);
        
        StackPane sp = new StackPane();
        sp.getChildren().addAll(rectangle, new Text());
        grid.add(sp, col, row);
    
        sp.setOnMouseClicked(e -> {
            handleCellClick(row, col);
        });
    }
    

    protected void handleCellClick(int row, int col) {
        System.out.println("Clicked at row " + row + ", col " + col);
    }

    protected void setRecValue(int row, int col, CellInfo ci) {
        Coordinate coordinate = new Coordinate(row, col);
        if (coordinate != null && jeuTreeMap.get(coordinate) != null) {
            jeuTreeMap.get(coordinate).setInfo(ci);
            setRecColor(row, col, ci == CellInfo.EMPTY ? Color.WHITE : Color.RED);
        }
    }

    protected void setRecColor(int row, int col, Color newColor) {
        for (int i = 0; i < grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col) {
                if (grid.getChildren().get(i) instanceof StackPane stackPane) {
                    ((Rectangle) stackPane.getChildren().get(0)).setFill(newColor);
                }
            }
        }
    }

    protected void afficheCase(int row, int col){
        for (int i = 0; i < grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col) {
                if (grid.getChildren().get(i) instanceof StackPane stackPane) {
                    ((Text)stackPane.getChildren().get(1)).setText(jeuTreeMap.get(new Coordinate(row,col)).toString());
                }
            }
        }
    }
    public Color getColor(int row, int col) {
        for (Node node : grid.getChildren()) {
            if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col && node instanceof StackPane stackPane) {
                return (Color) ((Rectangle) stackPane.getChildren().get(0)).getFill();
            }
        }
        return null; 
    }

    protected boolean isGreenCell(int row, int col) {
        Coordinate coordinate = new Coordinate(row, col);
        Cell cell = jeuTreeMap.get(coordinate);
        return cell != null && cell.getInfoCell() == CellInfo.EMPTY;
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage arg0) throws Exception {
        initializePlateau();
    }
}
