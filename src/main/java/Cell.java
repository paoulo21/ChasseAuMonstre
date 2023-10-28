package main.java;

import java.util.HashMap;
import java.util.Map;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui initialise une cellule.</p>
 * La classe Cell permet de créer une cellule.
 * @see ICoordinate
 * @see CellInfo
 * @see Coordinate
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Cell {
    /**
     * L'emplacement de la cellule dans la grille
     * @see ICoordinate
     */
    private ICoordinate coordinate;
    /**
     * <p>Le type de la cellule</p>
     * Permet de connaitre type de la cellule : mur, vide, monstre, chasseur, sortie représenté par les caractères suivants : W, E, M, H, X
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
        put('X', CellInfo.EXIT);
        put('W', CellInfo.WALL);
        put('M', CellInfo.MONSTER);
        put('E', CellInfo.EMPTY);
        put('H', CellInfo.HUNTER);
        }
    };
    private static final int DEFAULT_TURN = 0;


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
        this(coordinate, infoCell, DEFAULT_TURN);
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
     * @param infoCell
     */
    public void setInfo(CellInfo infoCell) {
        this.infoCell = infoCell;
    }

    /**
     * @param turn
     */
    public void setTurn(int turn) {
        if(this.turn < 0){
            throw new IllegalArgumentException("Le tour donné est négatif est n'est donc pas valide");
        }
        this.turn = turn;
    }
}