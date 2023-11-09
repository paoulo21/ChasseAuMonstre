package main.javafx;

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
    List<Coordinate> discover;


    /**
     * Constructeur par défaut
     */
    public HunterView() {
        super();
        this.discover = new ArrayList<>();
        initializePlateau();
    }
    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public HunterView(Game game){
        super(game);
        this.discover = new ArrayList<>();
        initializePlateau();
        this.setOnShown(e -> {
            hasshot = false;
            buttonChangeTurn.setVisible(false);
        });
    }
    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row
     * @param  col
     */
    @Override
    protected void handleCellClick(int row, int col) {
        if (super.game.getIsTurnHunter() && !hasshot) {
            Coordinate clickedCoordinate = new Coordinate(row , col);
            Cell clickedCell = gameTreeMap.get(clickedCoordinate);

            if (clickedCell != null ) {
                showCase(row,col);
                this.discover.add(new Coordinate(row,col));
                hasshot = true;
                buttonChangeTurn.setVisible(true);
            } else {
                System.out.println("Déplacement impossible : la case est null");
            }
        }else{
            showPopup("Ce n'est pas ton tour");
        }
    }

}
