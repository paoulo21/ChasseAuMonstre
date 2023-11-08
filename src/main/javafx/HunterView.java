package main.javafx;

import javafx.stage.Stage;
import main.java.*;

import java.util.ArrayList;
import java.util.List;
/**
 * <p>Classe affichant la vue du Chasseur</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class HunterView extends PlateauStage implements Observer {

    private boolean hasshot = false;
    List<Coordinate> decouvert;

    /**
     * Constructeur par défaut
     */
    public HunterView() {
        super();
        decouvert = new ArrayList<>();
        initializePlateau();
    }
    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public HunterView(Game game){
        super(game);
        decouvert = new ArrayList<>();
        initializePlateau();
    }
    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row
     * @param  col
     */
    @Override
    protected void handleCellClick(int row, int col) {
        if (super.game.getIsTurnHunter()) {
            Coordinate clickedCoordinate = new Coordinate(row , col);
            Cell clickedCell = jeuTreeMap.get(clickedCoordinate);

            if (clickedCell != null ) {
                afficheCase(row,col);
                //decouvert.add(new Coordinate(row,col));
                hasshot = true;
                super.game.notifyMonsterMove();
            } else {
                System.out.println("Déplacement impossible : la case est null");
            }
        }else{
            afficherPopup("Ce n'est pas ton tour");
        }
    }

    /*@Override
    public void start(Stage primaryStage) {
        initializePlateau();
    }

    public static void main(String[] args) {
        launch(args);
    }*/
}
