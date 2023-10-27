package main.java;

import java.util.HashMap;
import java.util.Map;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

public class Cell {
    private ICoordinate coordinate;
    private CellInfo infoCell;
    private int turn;
    public static final Map<Character, CellInfo> TOCELLINFO = new HashMap<>() {
        {
        put('W', CellInfo.WALL);
        put('E', CellInfo.EMPTY);
        put('H', CellInfo.HUNTER);
        put('M', CellInfo.MONSTER);
        put('X', CellInfo.EXIT);
        }
    };

    /**
     * Constructeur de la classe Cell (completement défini)
     * @param coordinate
     * @param infoCell
     * @param turn
     */
    public Cell(ICoordinate coordinate, CellInfo infoCell, int turn) {
        this.coordinate = coordinate;
        this.infoCell = infoCell;
        this.turn = turn;
    }

    /**
     * @param coordinate
     * @param infoCell
     */
    public Cell(ICoordinate coordinate, CellInfo infoCell) {
        this(coordinate, infoCell, 1);
    }

    public Cell(ICoordinate coordinate,char c){
        this(coordinate, TOCELLINFO.get(c));
    }

    public ICoordinate getCoordinate() {
        return this.coordinate;
    }

    public int getColumn() {
        return this.coordinate.getCol();
    }

    public int getRow() {
        return this.coordinate.getRow();
    }

    public CellInfo getInfoCell() {
        return this.infoCell;
    }

    public int getTurn() {
        return this.turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }


}