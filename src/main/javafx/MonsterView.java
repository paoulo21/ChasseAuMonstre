package main.javafx;

import main.java.*;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * <p>La class qui gère la vue du Monstre</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class MonsterView extends Plateau {
    private int monsterRow;
    private int monsterCol;
    private boolean hasMoved = true;
    private boolean monsterPopupBloquant = false;
    private Alert monsterPopup;
    private Stage monsterPopupStage; 

    /**
     * Constructeur avec un parametre Game
     * @param game
     */
    public MonsterView(Game game) {
        super(game);
        monsterPopupStage = new Stage();
        this.monsterCol = game.getMonsterCoordinate().getCol();
        this.monsterRow = game.getMonsterCoordinate().getRow();
        initializePlateau();
        initializeMonster();
        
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
        initializeMonster();
    }
    /**
     * Constructeur sans paramtre
     */
    public MonsterView() {
        super();
        this.monsterRow = this.affciherMonster().getRow();
        this.monsterCol = this.affciherMonster().getCol();

        initializePlateau();
        initializeMonster();
    }

    private Coordinate affciherMonster(){
        for (int row = 0; row < getTailleX(); row++) {
            for (int col = 0; col < getTailleY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = jeuTreeMap.get(coordinate);

                if (cell != null && cell.getInfoCell() == CellInfo.MONSTER) {
                    return new Coordinate(row,col);
                }
            }
        }
        return null;
    }

    private void initializeMonster() {
        super.setRecValue(monsterRow, monsterCol, CellInfo.MONSTER);
        super.setRecColor(monsterRow, monsterCol, Color.RED);
        recalculateGreenCells();
        afficherWallsEnGris();
        affciherSortie();
    }

    private void moveMonster(int toRow, int toCol) {
        if ( ! super.game.getIsTurnHunter()) {
            if (isGreenCell(toRow, toCol)) {
                resetDistantGreenCells(toRow, toCol, 1);
        
                if (hasMoved) {
                    super.setRecValue(monsterRow, monsterCol, CellInfo.EMPTY);
                    super.setRecColor(monsterRow, monsterCol, Color.WHITE);
                } else {
                    hasMoved = false;
                }

                super.setRecValue(toRow, toCol, CellInfo.MONSTER);
                super.setRecColor(toRow, toCol, Color.RED);
                
                monsterRow = toRow;
                monsterCol = toCol;
        
                recalculateGreenCells(); 
                afficherWallsEnGris(); 
                affciherSortie();
                System.out.println(getColor(toRow, toCol));
                super.game.notifyMonsterMove();
            } else {
                System.out.println("Déplacement impossible : la case n'est pas verte.");
                System.out.println(super.jeuTreeMap.get(new Coordinate(toRow,toCol)));
            }
        }else{
            afficherPopup("Ce n'est pas ton tour");
        }

    }

    private void recalculateGreenCells() {
        Coordinate[] adjacentCoordinates = {
            new Coordinate(monsterRow - 1, monsterCol),
            new Coordinate(monsterRow, monsterCol - 1),
            new Coordinate(monsterRow, monsterCol + 1),
            new Coordinate(monsterRow + 1, monsterCol)
        };

        for (Coordinate coordinate : adjacentCoordinates) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            
            Cell cell = jeuTreeMap.get(coordinate);
            if (cell != null && cell.getInfoCell() != CellInfo.WALL) {
                super.setRecColor(adjRow, adjCol, Color.GREEN);
            }
        }
    }


    private void afficherWallsEnGris() {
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
        for (int row = 0; row < getTailleX(); row++) {
            for (int col = 0; col < getTailleY(); col++) {
                Coordinate coordinate = new Coordinate(row, col);
                Cell cell = jeuTreeMap.get(coordinate);

                if (cell != null && cell.getInfoCell() == CellInfo.EXIT) {
                    super.setRecColor(row, col, Color.BLUE);
                }
            }
        }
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

    @Override
    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row, col); 
        Cell clickedCell = jeuTreeMap.get(clickedCoordinate);

        if (super.getColor(row, col) == Color.GREEN) {
            moveMonster(row, col);
        }else if (super.getColor(row, col) == Color.BLUE){
            System.out.println("Vous allez sortir");
        } else if (clickedCell == null ) {
            System.out.println("C'est null");
        } else {
            System.out.println("Déplacement impossible : la case n'est pas disponible.");
            System.out.println(super.jeuTreeMap.get(new Coordinate(row,col)));
        }
    }


    

    /*@Override
    public void start(Stage primaryStage) {
        initializePlateau();
        initializeMonster();
    }

    @Override
    public void update(Subject subj) {

    }

    public static void main(String[] args) {
        launch(args);
    }*/
}
