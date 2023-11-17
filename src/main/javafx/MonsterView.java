package main.javafx;

import java.util.List;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.*;

/**
 * <p>La classe qui initialise la vue du monstre.</p>
 * @see PlateauStage
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class MonsterView extends PlateauStage {
    /**
     * Attribut permettant de stocker la ligne du monstre
     */
    private int monsterRow;
    /**
     * Attribut permettant de stocker la colonne du monstre
     */
    private int monsterCol;
    /**
     * Attribut permettant de savoir si le monstre a bougé
     */
    private boolean hasMoved; 
    private boolean printPossibleMove = false;

    /**
     * Constante qui permet de stocker le chemin vers les images
     */
    private static final String PATH_TO_IMG = "src/main/resources/textures";
    private static String texture = "/default/";

    

    /**
     * Constructeur avec un parametre Game
     * @param game le jeu
     */
    public MonsterView(Game game) {
        super(game);
        this.monsterCol = game.getMonsterCoordinate().getCol();
        this.monsterRow = game.getMonsterCoordinate().getRow();
        initializePlateau("Monster");
        initializeMonsterView();
        boolean show = true;
        this.setOnShown(e -> {
            hasMoved = false;
            buttonChangeTurn.setVisible(false);
        });
        
    }
    /**
     * Constructeur avec deux parametres qui sont les Coordonnées
     * @param monsterRow coordonnée de la ligne
     * @param monsterCol coordonnée de la colonne
     */
    public MonsterView(int monsterRow, int monsterCol) {
        this.monsterCol = monsterCol;
        this.monsterRow = monsterRow;
        initializePlateau("Monster");
        initializeMonsterView();
    }
    /**
     * Constructeur par défaut
     */
    public MonsterView() {
        super();
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        initializePlateau("Monster");
        initializeMonsterView();
    }


    public String toString() {
        return "/" + texture + "/";
    }

    public String toStringPath(){
        return PATH_TO_IMG + texture.toString();
    }
    public static void setTexture(String img) {
        texture ="/" + img +"/";
    }

    /**
     * Fonction qui permet d'afficher le monstre
     */
    private void displayMonster(boolean img){
        if(img){
            setRecImageBis(monsterRow,monsterCol,PATH_TO_IMG + this.texture.toString() +"monster.png");
            System.out.println(PATH_TO_IMG + this.texture.toString() +"monster.png");
        }else{
            setRecColor(monsterRow, monsterCol, Color.RED);
        }

    }

    

    public void displayWall(boolean img){
        if(img){
            for (int i = 0; i < super.game.getWallCoordinate().size(); i++) {
                setRecImageBis(super.game.getWallCoordinate().get(i).getRow(),super.game.getWallCoordinate().get(i).getCol(),"src/main/resources/wall.png");
            }
        }else{
            for (int i = 0; i < super.game.getWallCoordinate().size(); i++) {
                setRecColor(super.game.getWallCoordinate().get(i).getRow(), super.game.getWallCoordinate().get(i).getCol(), Color.GRAY);
            }
        }

    }

    private void displayExit(boolean img){
        Coordinate c = new Coordinate(super.game.getCoordinateCellInfo(CellInfo.EXIT).getRow(),super.game.getCoordinateCellInfo(CellInfo.EXIT).getCol());
        if(img){
            setRecImageBis(c.getRow(),c.getCol(),"src/main/resources/exit.png");
        }else{
            super.setRecColor(c.getRow(),c.getCol(),Color.BLUE);
        }
    }

    private void displayEmpty(boolean img){
        List<Coordinate> coo = super.game.getEmpty();
        if (img) {
            for (int i = 0; i < coo.size(); i++) {
                super.setRecImage(coo.get(i).getRow(),coo.get(i).getCol() , "src/main/resources/empty.png");
            }
        }else{
            for (int i = 0; i < coo.size(); i++) {
                super.setRecImage(coo.get(i).getRow(),coo.get(i).getCol() , "src/main/resources/empty.png");
            }
        }


    }


    /**
     * Fonction qui permet de générer les cases (pas terminer)
     * 
     */
    private void generateNearbyCell(boolean img){
        Coordinate[] listCoo  = super.game.generatePossibleToMove();
        if(printPossibleMove){
            for (Coordinate coo : listCoo) {
                int adjRow = coo.getRow();
                int adjCol = coo.getCol();
                if (super.game.getCell(adjRow, adjCol) !=null && super.game.getCell(adjRow, adjCol).getInfoCell().equals(CellInfo.EMPTY)){
                    if(listCoo[0].getRow() == adjRow && listCoo[0].getCol() == adjCol){
                        super.setRecImage(listCoo[0].getRow(), listCoo[0].getCol() , PATH_TO_IMG + "up.png");
                    }
                    if(listCoo[1].getRow() == adjRow && listCoo[1].getCol() == adjCol){
                        super.setRecImage(listCoo[1].getRow(), listCoo[1].getCol() , PATH_TO_IMG + "left.png");
                    }
                    if(listCoo[2].getRow() == adjRow && listCoo[2].getCol() == adjCol){
                        super.setRecImage(listCoo[2].getRow(), listCoo[2].getCol() , PATH_TO_IMG + "right.png");
                    }
                    if(listCoo[3].getRow() == adjRow && listCoo[3].getCol() == adjCol){
                        super.setRecImage(listCoo[3].getRow(), listCoo[3].getCol() , PATH_TO_IMG + "down.png");
                    }
                }
            }
        }else{
            this.displayEmpty(img);
        }
    }

    /**
     * Fonction qui permet d'afficher les images ou non
     * @param show si on veut afficher les images ou non
     */
    public void showImage(boolean show){
        if(show){
            displayMonster(true);
            displayWall(true);
            displayEmpty(true);
            displayExit(true);
        }else{
            displayMonster(false);
            displayWall(false);
            displayEmpty(false);
            generateNearbyCell(false);
            displayExit(false);
        }
        printPossibleMove = printPossibleMove ? false : true;
        if(printPossibleMove){
            generateNearbyCell(true);
        }

        
    }

    /**
     * Permet d'initialiser la vue du monstre
     */
    public void initializeMonsterView(){
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        showImage(true);
    }


        /**
         * @param toRow La ligne de la cellule de destination du monstre
         * @param toCol La colonne de la cellule de destination du monstre
         */
        public void moveMonster(int toRow,int toCol){
        if (!super.game.getIsTurnHunter() && !hasMoved) {
            if (super.game.moveMonster(toRow, toCol)) {
                setRecColor(this.monsterRow, this.monsterCol, Color.RED);
                this.hasMoved = true;
                this.monsterRow = toRow;
                this.monsterCol = toCol;
                initializePlateau("Monster");
                initializeMonsterView();
                buttonChangeTurn.setVisible(true); 
            }

        }else{
            showPopup("C'est pas ton tour !!! ");
        }
    }


    
    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row, col); 
        Cell clickedCell = gameTreeMap.get(clickedCoordinate);
        moveMonster(row, col);
    }

 

}