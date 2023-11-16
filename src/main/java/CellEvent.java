package main.java;

import java.io.Serializable;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise un evenement de cellule.</p>
 * La classe Cell permet de créer un evenement sur la cellule.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 * @see ICellEvent
 */
public class CellEvent implements ICellEvent, Serializable{
    private static final long serialVersionUID = 1L;
    /**
     * La coordonnée de la case
     * @see ICoordinate
     */
    private ICoordinate coordinate; // Compliant, Address is serializable
    /**
     * L'information de la case
     * @see CellInfo
     */
    private CellInfo cellinfo;
    /**
     * Le tour ou la case à été decouverte
     */
    private int turn;

    private static final int DEFAULT_TURN = 0;

    /**
     * Constructeur de la classe CellEvent (completement défini)
     * @param coordinate la coordonnée de la case
     * @param cellinfo l'information de la case
     * @param turn le tour où la case a été tiré
     */
    public CellEvent(Coordinate coordinate, CellInfo cellinfo, int turn){
        this.coordinate = coordinate;
        this.cellinfo = cellinfo;
        this.turn = turn;
    }

    /**
     * Constructeur de la classe CellEvent (partiellement défini)
     * @param coordinate la coordonnée de la case
     * @param cellinfo l'information de la case
     * @see CellEvent#CellEvent(Coordinate, CellInfo, int)
     */
    public CellEvent(Coordinate coordinate, CellInfo cellinfo){
        this(coordinate, cellinfo, DEFAULT_TURN);
    }

    /**
     * @return Permet de save a quelle tour la case a été tirée
     */
    public int getTurn() {
        return this.turn;
    }
    
    /**
     * @return le statut de la case
     * @see CellInfo
     */
    public CellInfo getState(){
        return this.cellinfo;
    }

    /**
     * @return la coordonnée de la case
     * @see ICoordinate
     */
    public ICoordinate getCoord(){
        return this.coordinate;
    }

    /**
     * Permet de modifier la coordonnée de la case
     * @param coordinate la coordonnée de la case à modifier
     */
    public void setCoordinate(ICoordinate coordinate) {
        this.coordinate = coordinate;
    }

    /**
     * Permet de modifier le type de la cellule
     * @param infoCell l'information de la cellule a modifier par celle actuelle
     * @see CellInfo
     */
    public void setInfo(CellInfo infoCell) {
        this.cellinfo = infoCell;
    }

    /**
     * Permet de modifier le tour oû la cellule à été decouverte
     * @param turn le tour a modifier par celui actuel
     * @throws IllegalArgumentException si le tour donné est pas valide
     */
    public void setTurn(int turn) {
        if(this.turn < 0){
            throw new IllegalArgumentException("Le tour donné est négatif est n'est donc pas valide");
        }
        this.turn = turn;
    }

    /**
     * Permet de savoir si c'est la case où se trouve le monstre
     * @return True si la monstre est présent, false sinon
     */
    public boolean isMonster(){
        return this.cellinfo.equals(CellInfo.MONSTER);
    }

    /**
     * Permet de savoir si cette case est un mur
     * @return True si c'est un mur, false sinon
     */
    public boolean isWall(){
        return this.cellinfo.equals(CellInfo.WALL);
    }

    /**
     * Permet de savoir si cette case est vide
     * @return True si elle est vide, false sinon
     */
    public boolean isEmpty(){
        return this.cellinfo.equals(CellInfo.EMPTY);
    }

    /**
     * Permet de savoir si cette case est la sortie
     * @return True si c'est la sortie, false sinon
     */
    public boolean isExit(){
        return this.cellinfo.equals(CellInfo.EXIT);
    }

    public String toString(){
        return this.cellinfo.toString();
    }
}
