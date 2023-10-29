package main.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class Plateau extends Application {
    int taille;
    public static final int TAILLE_DEFAUT = 10;
    public static final int TAILLE_MIN = 5;
    public static final int TAILLE_MAX = 20;

    
    public Plateau(int taille) {
        this.taille = taille;
    }

    public Plateau() {
        this(TAILLE_DEFAUT);
    }

    private void initializePlateau() {
        GridPane grid = createGrid(taille);
        addRowNumbers(grid, taille);
        addColumnNumbers(grid, taille);
        VBox vbox = new VBox(grid);
        vbox.setStyle("-fx-alignment: center;");
        HBox hbox = new HBox(vbox);
        hbox.setStyle("-fx-alignment: center;");

        Scene scene = new Scene(hbox);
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
        GridPane grid = new GridPane();
        grid.setHgap(0);
        grid.setVgap(0);
        double tailleRec = 700.0 / taille;

        for (int ligne = 0; ligne < taille; ligne++) {
            Text textRow = createText(Integer.toString(ligne + 1));
            grid.add(textRow, 0, ligne);

            for (int colonne = 0; colonne < taille; colonne++) {
                Rectangle rectangle = createRectangle(tailleRec, ligne, colonne);
                grid.add(rectangle, colonne + 1, ligne);
            }
        }
        return grid;
    }

    private Text createText(String text) {
        Text textNode = new Text(text);
        textNode.setTextAlignment(TextAlignment.CENTER);
        return textNode;
    }

    private Rectangle createRectangle(double tailleRec, int row, int col) {
        Rectangle rectangle = new Rectangle(tailleRec, tailleRec);
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.WHITE);

        rectangle.setOnMouseEntered(e -> {
            changeColorToBlue(rectangle);
            displayPosition(row + 1, col + 1);
        });

        rectangle.setOnMouseExited(e -> {
            changeColorToWhite(rectangle);
            clearPosition();
        });

        return rectangle;
    }

    private void displayPosition(int row, int col) {
        // Affiche la position dans la grille lorsque la souris est sur un rectangle
        System.out.println("Position : Ligne " + row + ", Colonne " + col);
    }

    private void clearPosition() {
        // Efface la position lorsque la souris quitte le rectangle
        System.out.println("Position : ");
    }

    private void addRowNumbers(GridPane grid, int taille) {
        for (int i = 0; i < taille; i++) {
            Text textColumn = createText(Integer.toString(i + 1));
            grid.add(textColumn, i + 1, taille);
        }
    }

    private void addColumnNumbers(GridPane grid, int taille) {
        for (int i = 0; i < taille; i++) {
            Text textRow = createText(Integer.toString(i + 1));
            grid.add(textRow, 0, i);
        }
    }

    @Override
    public void start(Stage primaryStage) {
        initializePlateau();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void changeColorToBlue(Rectangle rectangle) {
        rectangle.setFill(Color.RED);
    }

    private void changeColorToWhite(Rectangle rectangle) {
        rectangle.setFill(Color.WHITE);
    }
}
