package main.javafx;

import java.util.TreeMap;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.Cell;
import main.java.Coordinate;
import main.java.Game;
import main.java.Subject;

public class MonsterView extends Plateau {
    private int monsterRow;
    private int monsterCol;
    private boolean hasMoved = false;

    public MonsterView(Game game) {
        super(game);
    }

    public MonsterView(int monsterRow, int monsterCol) {
        this.monsterCol = monsterCol;
        this.monsterRow = monsterRow;
    }

    public MonsterView() {
        super();
        this.monsterRow = 0;
        this.monsterCol = 0;
    }

    public void initializeMonster() {
        super.setRecValue(monsterRow, monsterCol, CellInfo.MONSTER);
        super.setRecColor(monsterRow, monsterCol, Color.RED);
        recalculateGreenCells();
        afficherWallsEnGris();
    }

    public void moveMonster(int toRow, int toCol) {
        if (isGreenCell(toRow, toCol)) {
            resetDistantGreenCells(toRow, toCol, 1);
    
            if (hasMoved) {
                super.setRecValue(monsterRow, monsterCol, CellInfo.EMPTY);
                super.setRecColor(monsterRow, monsterCol, Color.WHITE);
            } else {
                hasMoved = true;
            }
    
            super.setRecValue(toRow, toCol, CellInfo.MONSTER);
            super.setRecColor(toRow, toCol, Color.RED);
    
            
            monsterRow = toRow;
            monsterCol = toCol;
    
            recalculateGreenCells();  // Mettez à jour les cellules vertes autour du monstre
            afficherWallsEnGris();   // Affichez les murs en gris
    
        } else {
            System.out.println("Déplacement impossible : la case n'est pas verte.");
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

    public void afficherWallsEnGris() {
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
        } else if (clickedCell == null ) {
            System.out.println("C'est null");
        } else {
            System.out.println("Déplacement impossible : la case n'est pas disponible.");
        }
    }

    @Override
    public void start(Stage primaryStage) {
        initializePlateau();
        initializeMonster();
    }

    @Override
    public void update(Subject subj) {

    }

    public static void main(String[] args) {
        launch(args);
    }
}
