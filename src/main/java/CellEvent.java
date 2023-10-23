package main.java;

public class CellEvent implements ICellEvent{
    private Coordinate coordinate;
    Cellinfo cellinfo;


 Cellinfo getState(){
        return this.cellinfo;
    }

    public int getTurn(){
        return this.cellinfo.getTurn();
    }

    public ICoordinate getCoord(){
    }

    
}
