package main.java;

public class CellEvent{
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
