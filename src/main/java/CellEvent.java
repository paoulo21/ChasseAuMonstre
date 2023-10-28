package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise une evenement de cellule.</p>
 * La classe Cell permet de créer un evenement sur la cellule.
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 * @see ICellEvent
 */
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
    /**
     * Le tour ou la case à été decouverte
     */
    private int turn;

    /**
     * Constructeur de la classe CellEvent (completement défini)
     * @param coordinate la coordonnée de la case
     * @param cellinfo l'information de la case
     * @param turn 
     */
    public CellEvent(ICoordinate coordinate, CellInfo cellinfo, int turn){
        this.coordinate = coordinate;
        this.cellinfo = cellinfo;
        this.turn = turn;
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
