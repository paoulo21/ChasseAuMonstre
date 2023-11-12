package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.*;


public class MonsterView extends PlateauStage {
    private int monsterRow;
    private int monsterCol;
    private boolean hasMoved; 

    private static final String PATH_TO_IMG = "src/main/resources/";


    /**
     * Constructeur avec un parametre Game
     * @param game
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
     * @param monsterRow
     * @param monsterCol
     */
    public MonsterView(int monsterRow, int monsterCol) {
        this.monsterCol = monsterCol;
        this.monsterRow = monsterRow;
        initializePlateau("Monster");
        initializeMonsterView();
    }
    /**
     * Constructeur sans paramtre
     */
    public MonsterView() {
        super();
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();

        initializePlateau("Monster");
        initializeMonsterView();
    }

    public void displayMonster(){
        //setRecColor(monsterRow, monsterCol, Color.RED);
        setRecImageBis(monsterRow,monsterCol,"src/main/resources/monster.png");
    }

    

    public void displayWall(){
        for (int row = 0; row < getSizeX(); row++) {
            for (int col = 0; col < getSizeY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = gameTreeMap.get(coordinate);
                if (cell != null && cell.getInfoCell() == CellInfo.WALL) {
                    //super.setRecColor(row, col, Color.GRAY);
                    setRecImageBis(row,col,"src/main/resources/wall.png");
                }
            }
        }
    }

    private void displayExit(){
        Coordinate c = new Coordinate(super.game.getCoordinateCellInfo(CellInfo.EXIT).getRow(),super.game.getCoordinateCellInfo(CellInfo.EXIT).getCol());
        super.setRecColor(c.getRow(),c.getCol(),Color.BLUE);
        setRecImageBis(c.getRow(),c.getCol(),"src/main/resources/exit.png");
    }

    private void displayEmpty(){
        for (int row = 0; row < getSizeX(); row++) {
            for (int col = 0; col < getSizeY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = gameTreeMap.get(coordinate);
                if (cell != null && cell.getInfoCell() == CellInfo.EMPTY) {
                    setRecImageBis(row,col,"src/main/resources/grass.png");
                }
            }
        }

    }


    /**
     * Fonction qui permet de générer les cases (pas terminer)
     * 
     */
    private void generateNearbyCell(){
        Coordinate[] listCoo  = super.game.generatePossibleToMove();
        for (Coordinate coordinate : listCoo) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            if (super.game.getCell(adjRow, adjCol) !=null &&  super.game.getCell(adjRow, adjCol).getInfoCell().equals(CellInfo.EMPTY)) {
                if(!this.hasMoved){
                    super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                    super.setRecColor(adjRow, adjCol, Color.GREEN);
                    setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "up.png");
                    setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "left.png");
                    //setRecImageBis(super.game.getCoordinateToMove(2).getRow(),super.game.getCoordinateToMove(2).getCol(),PATH_TO_IMG + "right.png");
                    //setRecImageBis(super.game.getCoordinateToMove(3).getRow(),super.game.getCoordinateToMove(3).getCol(),PATH_TO_IMG + "down.png");
                }else{
                    if(!coordinate.equals(CellInfo.WALL) || !coordinate.equals(CellInfo.MONSTER) || !coordinate.equals(CellInfo.EXIT)){
                    setRecImageBis(super.game.getCoordinateToMove(0).getRow(),super.game.getCoordinateToMove(0).getCol(),PATH_TO_IMG + "grass.png");
                    setRecImageBis(super.game.getCoordinateToMove(1).getRow(),super.game.getCoordinateToMove(1).getCol(),PATH_TO_IMG + "grass.png");
                    //setRecImageBis(super.game.getCoordinateToMove(2).getRow(),super.game.getCoordinateToMove(2).getCol(),PATH_TO_IMG + "right.png");
                    //setRecImageBis(super.game.getCoordinateToMove(3).getRow(),super.game.getCoordinateToMove(3).getCol(),PATH_TO_IMG + "down.png");
                    }

                }
            }
        }
    }




    public void initializeMonsterView(){
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        displayMonster();
        displayWall();
        displayEmpty();
        generateNearbyCell();
        displayExit();
    }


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