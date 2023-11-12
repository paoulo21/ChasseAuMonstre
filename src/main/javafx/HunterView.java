package main.javafx;

import main.java.*;

import java.util.ArrayList;
import java.util.List;
/**
 * <p>Classe affichant la vue du Chasseur</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class HunterView extends PlateauStage implements Observer {

    /**
     * Attribut permettant de savoir si le chasseur a tiré
     */
    private boolean hasshot = false;
    /**
     * Attribut permettant de stocker les coordonnées des cases découvertes
     */
    private List<Coordinate> discover;


    /**
     * Constructeur par défaut
     */
    public HunterView() {
        super();
        this.discover = new ArrayList<>();
        initializePlateau("Hunter");
    }
    /**
     * Constructeur avec un parametre Game
     * @param game le jeu
     */
    public HunterView(Game game){
        super(game);
        this.discover = new ArrayList<>();
        initializePlateau("Hunter");
        this.setOnShown(e -> {
            hasshot = false;
            buttonChangeTurn.setVisible(false);
        });
    }
    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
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
