package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class CellEvent implements ICellEvent{

    private Coordinate coordinate;
    private CellInfo cellinfo;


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
