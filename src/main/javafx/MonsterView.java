package main.javafx;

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

    /**
     * Constante qui permet de stocker le chemin vers les images
     */
    private static final String PATH_TO_IMG = "src/main/resources/";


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

    /**
     * Fonction qui permet d'afficher le monstre
     */
    public void displayMonster(boolean img){
        if(img){
        setRecImageBis(monsterRow,monsterCol,"src/main/resources/monster.png");
        }else{
            setRecColor(monsterRow, monsterCol, Color.RED);
        }

    }

    

    public void displayWall(boolean img){
        for (int row = 0; row < getSizeX(); row++) {
            for (int col = 0; col < getSizeY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = gameTreeMap.get(coordinate);
                if (cell != null && cell.getInfoCell() == CellInfo.WALL) {
                    if(img){
                        setRecImageBis(row,col,"src/main/resources/wall.png");
                    }else{
                        super.setRecColor(row, col, Color.GRAY);
                    }
                }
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
        for (int row = 0; row < getSizeX(); row++) {
            for (int col = 0; col < getSizeY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = gameTreeMap.get(coordinate);
                if (cell != null && cell.getInfoCell() == CellInfo.EMPTY) {
                    if(img){
                        setRecImageBis(row,col,"src/main/resources/grass.png");
                    }else{
                        super.setRecColor(row, col, Color.WHITE);
                    }
                }
            }
        }

    }


    /**
     * Fonction qui permet de générer les cases (pas terminer)
     * 
     */
    private void generateNearbyCell(boolean img){
        Coordinate[] listCoo  = super.game.generatePossibleToMove();
        for (int i = 0; i < listCoo.length; i++) {
            int adjRow = listCoo[i].getRow();
            int adjCol = listCoo[i].getCol();
            if ( super.game.getCell(adjRow, adjCol) !=null &&  super.game.getCell(adjRow, adjCol).getInfoCell() == CellInfo.EMPTY ){
                if(!this.hasMoved){
                    setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "up.png");
                    setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "left.png");
                }
                }else{
                        super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                        super.setRecColor(adjRow, adjCol, Color.GREEN);
                }
            }else{
                if(!listCoo[i].equals(CellInfo.WALL) || !coordinate.equals(CellInfo.MONSTER) || !coordinate.equals(CellInfo.EXIT)){
                    if(img){
                        setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "grass.png");
                        setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "grass.png");
                    }else{
                        super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                        super.setRecColor(adjRow, adjCol, Color.WHITE);
                    }
                }
            }  
        }
        /*
        for (Coordinate coordinate : listCoo) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            if ( super.game.getCell(adjRow, adjCol) !=null &&  super.game.getCell(adjRow, adjCol).getInfoCell() == CellInfo.EMPTY ) {
                if(!this.hasMoved){
                    if(img){
                        setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "up.png");
                        setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "left.png");
                    }else{
                        super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                        super.setRecColor(adjRow, adjCol, Color.GREEN);
                    }
                }else{
                    if(!coordinate.equals(CellInfo.WALL) || !coordinate.equals(CellInfo.MONSTER) || !coordinate.equals(CellInfo.EXIT)){
                        if(img){
                            setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "grass.png");
                            setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "grass.png");
                        }else{
                            super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                            super.setRecColor(adjRow, adjCol, Color.WHITE);
                        }
                    }
                }
            }
        }*/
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


    @Override
    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row, col); 
        Cell clickedCell = gameTreeMap.get(clickedCoordinate);
        moveMonster(row, col);
    }

 

}