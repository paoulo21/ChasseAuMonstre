package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class CellEvent implements ICellEvent{

    /**
     * La coordonnée de la case
     * @see Coordinate
     */
    private Coordinate coordinate;
    /**
     * L'information de la case
     * @see CellInfo
     */
    private CellInfo cellinfo;

    /**
     * @return le type de l'information de la case
     */
    public CellInfo getState(){
        return this.cellinfo;
    }

    public int getTurn(){
        return 0;
        //this.cellinfo.getTurn();
    }

    public ICoordinate getCoord(){
        return null;
    }

    
}
