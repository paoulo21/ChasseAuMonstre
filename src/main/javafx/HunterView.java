package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.*;

import java.util.ArrayList;
import java.util.List;

public class HunterView extends Plateau {

    private boolean hasshot = false;
    List<Coordinate> decouvert;


    public HunterView() {
        super();
        decouvert = new ArrayList<>();
    }

    private boolean isInsideBounds(int row, int col) {
        return row >= 0 && row < taille && col >= 0 && col < taille;
    }

    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row + 1, col + 1);
        Cell clickedCell = jeuTreeMap.get(clickedCoordinate);

        if (clickedCell != null ) {
            afficheCase(row,col);
            hasshot = true;
        } else {
            System.out.println("Déplacement impossible : la case n'est pas vide.");
        }
    }

    @Override
    public void start(Stage primaryStage) {
        initializePlateau();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
