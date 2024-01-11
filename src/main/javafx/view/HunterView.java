package main.javafx.view;

import main.java.*;
import main.javafx.party.PlateauStage;

import java.util.ArrayList;
import java.util.List;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
/**
 * <p>Classe affichant la vue du Chasseur</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class HunterView extends PlateauStage {

    /**
     * Attribut permettant de savoir si le chasseur a tiré
     */
    private boolean hasshot = false;

    /**
     * Attribut permettant de stocker les coordonnées des cases découvertes
     */
    private List<Coordinate> discover;

    /**
     * Chemin vers les images
     */
    private static final String PATH_TO_IMG = "src/main/resources/textures/";

    /**
     * le pack de texture
     */
    private static String texture ;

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
            System.out.println("IA MONSTRE :" + super.game.isHunterAI());
            if (super.game.isHunterAI()) {
                shootAI();
            }
        });
    }

    public String toString() {
        return "/" + texture + "/";
    }

    /**
     * Permet de récupérer le chemin vers les images du pack de texture
     * @return le chemin vers les images du pack de texture
     */
    public String toStringPath(){
        return PATH_TO_IMG + texture;
    }

    /**
     * Permet de changer le pack de texture
     * @param img le chemin vers les images du nouveau pack de texture
     */
    public static void setTexture(String img) {
        texture ="/" + img +"/";
    }

    /**
     * Permet de récupérer le pack de texture
     * @return le pack de texture
     */
    public static String getTexture() {
        return texture;
    }

    /**
     * Fonction gérant le clic sur une case de la grille
     * @param row la coordonnée de la ligne
     * @param col la coordonnée de la colonne
     */
    @Override
    protected void handleCellClick(int row, int col) {
        if (game.isGameOver()) {
            showPopup("La partie est terminé !");
        } else {
            if (game.getIsTurnHunter() && !hasshot) {
                Coordinate clickedCoordinate = new Coordinate(row, col);
                Cell clickedCell = gameTreeMap.get(clickedCoordinate);

                if (clickedCell != null) {
                    if (PlateauStage.getIsImg()){
                        if (clickedCell.isExit()) {
                            setRecImageHunter(row, col, this.getStringPathTexturePack() + "empty.gif");
                        } else {
                            setRecImageHunter(row, col, this.getStringPathTexturePack() + (gameTreeMap.get(new Coordinate(row, col)).toString().toLowerCase()) + ".gif");
                        }
                    } else {
                        showCase(row, col);
                    }
                        this.discover.add(new Coordinate(row, col));
                        hasshot = true;
                        buttonChangeTurn.setVisible(true);
                        clickedCell.getShot(game.getTurn());
                        game.hunterShoot(row, col);
                } else {
                    System.out.println("Déplacement impossible : la case est null");
                }
            } else {
                showPopup("Ce n'est pas ton tour");
            }
        }
    }

    /**
     * Permet a l'IA de se tirer
     */
    public void shootAI(){
        Coordinate coo = super.game.getHunter().getHunterStrategy().play();

        handleCellClick(coo.getRow(),coo.getCol());
    }

    /**
     * Fonction permettant d'afficher la case
     * @param img si on veut afficher une image ou non
     */
    private void displayWall(boolean img){
        Coordinate coord = discover.get(discover.size());
        if (coord != null && coord.equals(CellInfo.WALL)) {
            if(img){
                setRecImage(coord.getRow(),coord.getCol(),PATH_TO_IMG + texture +"wall.gif");
            }else{
                super.setRecColor(coord.getRow(),coord.getCol(), Color.GRAY);
            }
        }
    }

    /**
     * <p>Fonction permettant d'afficher une case vide</p>
     * @param img si on veut afficher une image ou non
     */
    private void displayEmpty(boolean img) {
        Coordinate coord = discover.get(discover.size());
        if (coord != null && coord.equals(CellInfo.WALL)) {
            if(img){
                setRecImage(coord.getRow(),coord.getCol(),PATH_TO_IMG + texture + "empty.gif");
            }else{
                super.setRecColor(coord.getRow(),coord.getCol(), Color.WHITE);
            }
        }
    }

    /**
     * <p>Fonction permettant d'afficher la sortie</p>
     * Etan donnée que le chasseur ne peut pas voir la sortie, on affiche une case vide
     * @param img si on veut afficher une image ou non
     */
    private void displayExit(boolean img) {
        displayEmpty(img);
    }

    /**
     * <p>Fonction permettant d'afficher le monstre</p>
     * @param img si on veut afficher une image ou non
     */
    private void displayMonster(boolean img) {
        Coordinate coord = discover.get(discover.size());
        if (coord != null && coord.equals(CellInfo.WALL)) {
            if(img){
                setRecImage(coord.getRow(),coord.getCol(),PATH_TO_IMG + texture + "monster.gif");
            }else{
                super.setRecColor(coord.getRow(),coord.getCol(), Color.RED);
            }
        }
    }
   
    /**
     * <p>Fonction permettant d'afficher les cases adjacentes</p>
     * Etan donnée que le chasseur ne peut pas voir les cases adjacentes, on affiche une case vide
     * @param img si on veut afficher une image ou non
     */
    private void generateNearbyCell(boolean img) {
        displayEmpty(img);
    }

    /**
     * <p>Fonction permettant d'afficher les cases avec ou sans image</p>
     * @param img si on veut afficher une image ou non
     */
    public void showImage(boolean img) {
        if(img){
            displayMonster(true);
            displayWall(true);
            displayEmpty(true);
            generateNearbyCell(true);
            displayExit(true);
        }else{
            displayMonster(false);
            displayWall(false);
            displayEmpty(false);
            generateNearbyCell(false);
            displayExit(false);
        }
    }

    /**
     * <p> A COMPLETER Fonction permettant d'initialiser la vue du chasseur</p>
     */
    public void initializeHunterView(){
        showImage(true);
    }

}
