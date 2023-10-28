package main.javafx;
import java.util.Scanner;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Plateau extends Application {
    int tailleX;
    int tailleY;
    public static final int TAILLE_DEFAUT = 10;
    public static final int TAILLE_MIN = 5;
    public static final int TAILLE_MAX = 25;

    public Plateau(int tailleX, int tailleY) {
        this.tailleX = tailleX;
        this.tailleY = tailleY;
    }

    public Plateau(int taille) {
        this(taille, taille);
    }

    public Plateau() {
        this(TAILLE_DEFAUT, TAILLE_DEFAUT);
    }

    private void initializePlateau() {
        Scanner sc = new Scanner(System.in);
        int taille = sc.nextInt();
        taille = taille(taille);
        GridPane grid = new GridPane();
        sc.close();

        double cellSize = 500.0 / taille; // Taille initiale de 200, ajustez selon vos besoins

        for (int ligne = 0; ligne < taille; ligne++) {
            for (int colonne = 0; colonne < taille; colonne++) {
                Rectangle rectangle = new Rectangle(cellSize, cellSize);
                rectangle.setStroke(Color.BLACK);
                rectangle.setFill(Color.WHITE);

                rectangle.setOnMouseEntered(e -> {
                    changeColorToBlue(rectangle);
                });

                rectangle.setOnMouseExited(e -> {
                    changeColorToWhite(rectangle);
                });

                grid.add(rectangle, colonne, ligne);
            }
        }

        Scene scene = new Scene(grid);
        Stage primaryStage = new Stage();
        primaryStage.setScene(scene);
        primaryStage.setTitle("Plateau de jeu");
        primaryStage.show();
    }

    @Override
    public void start(Stage primaryStage) {
        initializePlateau();
    }

    public static void main(String[] args) {
        launch(args);
    }

    // Fonction de vérification
    private static int taille(int taille) {
        if (taille < TAILLE_MIN)
            return TAILLE_MIN;
        if (taille > TAILLE_MAX)
            return TAILLE_MAX;
        return taille;
    }

    // Fonction live
    private void changeColorToBlue(Rectangle rectangle) {
        rectangle.setFill(Color.RED);
    }

    private void changeColorToWhite(Rectangle rectangle) {
        rectangle.setFill(Color.WHITE);
    }
}
