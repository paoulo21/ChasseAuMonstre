package main.java;

import java.util.HashMap;
import java.util.Map;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui initialise une cellule.</p>
 * La classe Cell permet de créer une cellule.
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Cell {
    /**
     * La coordonnée de la cellule
     * @see ICoordinate
     */
    private ICoordinate coordinate;
    /**
     * L'information de la cellule
     * @see CellInfo
     */
    private CellInfo infoCell;
    /**
     * Le tour ou la cellule à été decouverte
     */
    private int turn;
    /**
     * <p>Map qui permet de convertir un caractère en CellInfo</p>
     * Cette map permet de convertir un caractère en un CellInfo
     * @see Map
     * @see CellInfo
     * @see Character (Type primitif de Java pour les caractères)
     */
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
     * Constructeur de la classe Cell (partiellement défini avec le tour à 1)
     * @see ICoordinate
     * @see CellInfo
     * @param coordinate
     * @param infoCell
     */
    public Cell(ICoordinate coordinate, CellInfo infoCell) {
        this(coordinate, infoCell, 1);
    }

    /**
     * <p>Constructeur de la classe Cell partiellement défini</p>
     * avec le tour à 1 et le caractère à convertir en CellInfo
     * @param coordinate
     * @param c
     */
    public Cell(ICoordinate coordinate,char c){
        this(coordinate, TOCELLINFO.get(c));
    }

    /**
     * @return la coordonnée de la cellule
     * @see ICoordinate
     */
    public ICoordinate getCoordinate() {
        return this.coordinate;
    }

    /**
     * @return La coordonnée de colonne
     */
    public int getColumn() {
        return this.coordinate.getCol();
    }

    /**
     * @return La coordonnée de ligne
     */
    public int getRow() {
        return this.coordinate.getRow();
    }

    /**
     * @return l'information de la cellule
     */
    public CellInfo getInfoCell() {
        return this.infoCell;
    }

    /**
     * @return le tour oû la cellule à été decouverte
     */
    public int getTurn() {
        return this.turn;
    }

    /**
     * @param turn le tour de déouverte de la cellule a changer
     */
    public void setTurn(int turn) {
        this.turn = turn;
    }


}