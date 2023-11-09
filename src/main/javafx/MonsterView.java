package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.*;


public class MonsterView extends PlateauStage {
    private int monsterRow;
    private int monsterCol;
    private boolean hasMoved; 


    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public MonsterView(Game game) {
        super(game);
        this.monsterCol = game.getMonsterCoordinate().getCol();
        this.monsterRow = game.getMonsterCoordinate().getRow();
        initializePlateau();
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
        initializePlateau();
        initializeMonsterView();
    }
    /**
     * Constructeur sans paramtre
     */
    public MonsterView() {
        super();
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();

        initializePlateau();
        initializeMonsterView();
    }




    public void afficherMonstre(){

        setRecColor(monsterRow, monsterCol, Color.RED);
    }

    public void afficherWallsEnGris(){
        for (int row = 0; row < getSizeX(); row++) {
            for (int col = 0; col < getSizeY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = gameTreeMap.get(coordinate);

                if (cell != null && cell.getInfoCell() == CellInfo.WALL) {
                    super.setRecColor(row, col, Color.GRAY);
                }
            }
        }
    }

    private void affciherSortie(){
        Coordinate c = new Coordinate(super.game.getCoordinateCellInfo(CellInfo.EXIT).getRow(),super.game.getCoordinateCellInfo(CellInfo.EXIT).getCol());
        super.setRecColor(c.getRow(),c.getCol(),Color.BLUE);
    }



    private void generateGreenCell(){
        Coordinate[] listCoo  = super.game.generatePossibleToMove();
        for (Coordinate coordinate : listCoo) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            if (super.game.getCell(adjRow, adjCol) !=null &&  super.game.getCell(adjRow, adjCol).getInfoCell() == CellInfo.EMPTY) {
                super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                super.setRecColor(adjRow, adjCol, Color.GREEN);
            }
        }
    }

    private void removeGreenCell(){
        Coordinate[] listCoo  = super.game.generatePossibleToMove();
        for (Coordinate coordinate : listCoo) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            if (super.game.getCell(adjRow, adjCol) !=null &&  super.game.getCell(adjRow, adjCol).getInfoCell() == CellInfo.EMPTY) {
                super.setRecColor(adjRow, adjCol, Color.WHITE);
                System.out.println("je met en blanc !!!");
            }
        }
    }

    public void moveMonster(int toRow,int toCol){
        if (!super.game.getIsTurnHunter() && !hasMoved) {
            if (super.game.moveMonster(toRow, toCol)) {
                removeGreenCell();
                setRecColor(this.monsterRow, this.monsterCol, Color.WHITE);
                this.hasMoved = true;
                buttonChangeTurn.setVisible(true);  
                this.monsterRow = toRow;
                this.monsterCol = toCol;
                initializeMonsterView();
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


    public void initializeMonsterView(){
        
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        afficherMonstre();
        afficherWallsEnGris();
        generateGreenCell();
        affciherSortie();
        
    }

}