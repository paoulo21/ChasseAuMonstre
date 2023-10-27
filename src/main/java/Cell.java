package main.java;

import java.util.HashMap;
import java.util.Map;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui représente une cellule de la grille.</p>
 * La classe Cell est formé d'une position dans la grille, du type quelle représente et du tour auquel elle a été découverte (si elle a était découverte).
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
     * <p>Le tour auquel la cellule a été découverte</p>
     * Permet de savoir à quel tour la cellule a été découverte par le chasseur
     */
    private int turn;
    private static final int DEFAULT_TURN = 0;
    public static final Map<Character, CellInfo> TOCELLINFO = new HashMap<>() {
        {
        put('X', CellInfo.EXIT);
        put('W', CellInfo.WALL);
        put('M', CellInfo.MONSTER);
        put('E', CellInfo.EMPTY);
        put('H', CellInfo.HUNTER);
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
     * @param coordinate
     * @param infoCell
     */
    public Cell(ICoordinate coordinate, CellInfo infoCell) {
        this(coordinate, infoCell, DEFAULT_TURN);
    }

    /**
     * @param coordinate
     * @param c
     */
    public Cell(ICoordinate coordinate,char c){
        this(coordinate, TOCELLINFO.get(c));
    }

    /**
     * @return
     */
    public ICoordinate getCoordinate() {
        return this.coordinate;
    }

    /**
     * @return
     */
    public int getColumn() {
        return this.coordinate.getCol();
    }

    /**
     * @return
     */
    public int getRow() {
        return this.coordinate.getRow();
    }

    /**
     * @return
     */
    public CellInfo getInfoCell() {
        return this.infoCell;
    }

    /**
     * @return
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