package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class CellEvent implements ICellEvent{

    /**
     * La coordonnée de la case
     * @see Coordinate
     */
    private ICoordinate coordinate;
    /**
     * L'information de la case
     * @see CellInfo
     */
    private CellInfo cellinfo;
    private int turn;

    public CellEvent(int turn, CellInfo cellInfo, ICoordinate coord) {
        this.turn = turn;
        this.cellinfo = cellInfo;
        this.coordinate = coord;
    }

    /**
     * @return Permet de save a quelle tour la case a été tirée
     */
    public int getTurn() {
        return this.turn;
    }
    
    /**
     * @return le statut de la case
     */
    public CellInfo getState(){
        return this.cellinfo;
    }

    /**
     * @return la coordonnée de la case
     */
    public ICoordinate getCoord(){
        return this.coordinate;
    }

    
}
