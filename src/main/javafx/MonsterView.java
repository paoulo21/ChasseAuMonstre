package main.javafx;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import main.java.*;

public class MonsterView extends Plateau {
    Monster monstre = new Monster("monstre");
    private int monsterRow;
    private int monsterCol;
    private boolean hasMoved = false;

    public MonsterView() {
        super();
        this.monsterRow = 5;
        this.monsterCol = 5;
    }

    public void initializeMonster() {
        super.setRecValue(monsterRow, monsterCol, CellInfo.MONSTER);
        super.setRecColor(monsterRow, monsterCol, Color.RED);
        monstre.addCoordinate(new Coordinate(monsterRow, monsterCol));
        recalculateGreenCells();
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
    
            recalculateGreenCells();
            monstre.addCoordinate(new Coordinate(monsterRow,monsterCol));
        } else {
            System.out.println("Déplacement impossible : la case n'est pas verte.");
        }
    }
    
    private void resetDistantGreenCells(int toRow, int toCol, int maxDistance) {
        for (int row = 0; row < taille; row++) {
            for (int col = 0; col < taille; col++) {
                int distance = Math.abs(toRow - row) + Math.abs(toCol - col); 
                if (distance > maxDistance) {
                    super.setRecValue(row, col, CellInfo.EMPTY);
                    super.setRecColor(row, col, Color.WHITE);
                }
            }
        }
    }
    
    
    private void resetAdjacentGreenCells(int row, int col) {
        Coordinate[] adjacentCoordinates = {
            new Coordinate(row - 1, col - 1),
            new Coordinate(row - 1, col),
            new Coordinate(row - 1, col + 1),
            new Coordinate(row, col - 1),
            new Coordinate(row, col + 1),
            new Coordinate(row + 1, col - 1),
            new Coordinate(row + 1, col),
            new Coordinate(row + 1, col + 1)
        };
    
        for (Coordinate coordinate : adjacentCoordinates) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            if (isInsideBounds(adjRow, adjCol)) {
                super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
                super.setRecColor(adjRow, adjCol, Color.GREEN);
            }
        }
    }
    
    private boolean isInsideBounds(int row, int col) {
        return row >= 0 && row < taille && col >= 0 && col < taille;
    }
    
    

    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row + 1, col + 1);
        Cell clickedCell = jeuTreeMap.get(clickedCoordinate);

        if (clickedCell != null && clickedCell.getInfoCell() == CellInfo.EMPTY && super.getColor(row, col) == Color.GREEN) {
            moveMonster(row, col);
        } else {
            System.out.println("Déplacement impossible : la case n'est pas vide.");
        }
    }

    private void recalculateGreenCells() {
        Coordinate[] adjacentCoordinates = {
            new Coordinate(monsterRow - 1, monsterCol - 1),
            new Coordinate(monsterRow - 1, monsterCol),
            new Coordinate(monsterRow - 1, monsterCol + 1),
            new Coordinate(monsterRow, monsterCol - 1),
            new Coordinate(monsterRow, monsterCol + 1),
            new Coordinate(monsterRow + 1, monsterCol - 1),
            new Coordinate(monsterRow + 1, monsterCol),
            new Coordinate(monsterRow + 1, monsterCol + 1)
        };

        for (Coordinate coordinate : adjacentCoordinates) {
            int adjRow = coordinate.getRow();
            int adjCol = coordinate.getCol();
            super.setRecValue(adjRow, adjCol, CellInfo.EMPTY);
            super.setRecColor(adjRow, adjCol, Color.GREEN);
        }
    }


    

    @Override
    public void start(Stage primaryStage) {
        initializePlateau();
        initializeMonster(); // Ajoute un monstre par défaut lors du lancement
    }

    public static void main(String[] args) {
        launch(args);
    }
}
