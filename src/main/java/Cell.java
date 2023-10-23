package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

public class Cell implements ICellEvent  {
    String name;
    Coordinate coordinate;
    CellInfo infoCell;
    boolean isHere;
    
    @Override
    public ICoordinate getCoord() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCoord'");
    }
    @Override
    public CellInfo getState() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getState'");
    }
    @Override
    public int getTurn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTurn'");
    }
    
}