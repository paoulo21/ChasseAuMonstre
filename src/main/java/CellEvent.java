package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;

public class CellEvent implements ICellEvent{
    private Coordinate coordinate;
    Cellinfo cellinfo;


    public Cellinfo getState(){
        return this.cellinfo;
    }

    public int getTurn(){
        return this.cellinfo.getTurn();
    }

    public ICoordinate getCoord(){
    }

    
}
