package main.javafx;

import javafx.stage.Stage;
import main.java.*;

import java.util.ArrayList;
import java.util.List;

public class HunterView extends Plateau implements Observer {

    private boolean hasshot = false;
    List<Coordinate> decouvert;


    public HunterView() {
        super();
        decouvert = new ArrayList<>();
        initializePlateau();
    }

    public HunterView(Game game){
        super(game);
        initializePlateau();
    }

    @Override
    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row , col);
        Cell clickedCell = jeuTreeMap.get(clickedCoordinate);

        if (clickedCell != null ) {
            afficheCase(row,col);
            //decouvert.add(new Coordinate(row,col));
            hasshot = true;
        } else {
            System.out.println("Déplacement impossible : la case est null");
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
