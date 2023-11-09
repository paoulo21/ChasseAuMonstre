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


    public void initializeMonsterView(){
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        afficherMonstre();
        afficherWallsEnGris();
        resetDistantGreenCells(this.monsterRow,this.monsterCol,2);
        affciherSortie();
        
    }

    public void afficherMonstre(){

        setRecColor(monsterRow, monsterCol, Color.RED);
    }

    public void afficherWallsEnGris(){
        for (int row = 0; row < getTailleX(); row++) {
            for (int col = 0; col < getTailleY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = jeuTreeMap.get(coordinate);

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


    private void resetDistantGreenCells(int centerX, int centerY, int maxDistance) {
        for (int row = 0; row < getTailleX(); row++) {
            for (int col = 0; col < getTailleY(); col++) {
                int distance = Math.abs(centerX - row) + Math.abs(centerY - col);
                if (distance > maxDistance && super.getColor(row, col) == Color.GREEN) {
                    super.setRecValue(row, col, CellInfo.EMPTY);
                    super.setRecColor(row, col, Color.WHITE);
                }
            }
        }
    }

    public void moveMonster(int toRow,int toCol){
        if (!super.game.getIsTurnHunter() && !hasMoved) {
            if (super.game.moveMonster(toRow, toCol)) {
                setRecColor(this.monsterRow, this.monsterCol, Color.WHITE);
                this.hasMoved = true;
                buttonChangeTurn.setVisible(true);
                this.monsterRow = toRow;
                this.monsterCol = toCol;
                initializeMonsterView();
            }
            

        }else{
            afficherPopup("C'est pas ton tour !!! ");
        }
    }

    @Override
    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row, col); 
        Cell clickedCell = jeuTreeMap.get(clickedCoordinate);
        moveMonster(row, col);
    }

}
