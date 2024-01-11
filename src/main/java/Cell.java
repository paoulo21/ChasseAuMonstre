package main.java;

import java.io.Serializable;

import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui initialise une cellule.</p>
 * La classe Cell permet de créer une cellule.
 * @see CellEvent
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Cell implements Serializable {
    
    /**
     * Le caractere liée au contenue de la cellule
     */
    private char name;

    /**
     * L'événement de la cellule
     */
    private CellEvent ce;

    /**
     * Constructeur de la classe Cell
     * @param name le caractere liée au contenue de la cellule
     * @param ce l'événement de la cellule
     */
    public Cell(char name, CellEvent ce){
        this.name = name;
        this.ce = ce;
    }

    /**
     * <p>Permet la ICoodinate de la cellule</p>
     * @return la coordonnée de la cellule
     * @see ICoordinate
     */
    public ICoordinate getCoordinate() {
        return this.ce.getCoord();
    }

    /**
     * Permet de connaitre la coordonnée de colonne
     * @return La coordonnée de colonne
     */
    public int getColumn() {
        return getCoordinate().getCol();
    }

    /**
     * Permet de connaitre la coordonnée de ligne
     * @return La coordonnée de ligne
     */
    public int getRow() {
        return getCoordinate().getRow();
    }

    /**
     * Permet de connaitre le type de la cellule
     * @return l'information de la cellule
     * @see CellInfo
     */
    public CellInfo getInfoCell() {
        return this.ce.getState();
    }

    /**
     * Permet de connaitre le nom de la cellule
     * @return le nom de la cellule
     */
    public char getName() {
        return name;
    }

    /**
     * @param ci l'information de la cellule
     */
    public void setInfoCell(CellInfo ci) {
        this.ce.setInfo(ci);
    }

    /**
     * Permet de connaitre le tour oû la cellule à été decouverte
     * @return le tour oû la cellule à été decouverte
     */
    public int getTurn() {
        return this.ce.getTurn();
    }

    /**
     * Permet de modifier le type de la cellule
     * @param c le nom de la cellule
     * @param infoCell Le type de la cellule
     */
    public void set(char c, CellInfo infoCell) {
        this.ce.setInfo(infoCell);
        this.name = c;
    }

    /**
     * Permet de changer le nom
     * @param car le caractere a modifier par celui actuel
     */
    public void setName(char car) {
        this.name = car;
    }

    /**
     * Permet de modifier le tour oû la cellule à été decouverte
     * @param turn le tour a modifier par celui actuel
     * @throws IllegalArgumentException si le tour donné est pas valide
     */
    public void setTurn(int turn) {
        this.ce.setTurn(turn);
    }

    /**
     * Permet de'avoir une représentation visualisable de la cellule
     * @return la représentation visualisable de la cellule
     * @see CellEvent
     * @see CellEvent#toString()
     */
    public String toString(){
        return this.ce.toString();
    }

    /**
     * Permet de savoir si la case a été découverte ou non
     * @see CellEvent
     * @see CellEvent#getTurn()
     * @return True si la cellule a été tiré, false sinon
     */
    public boolean isShot(){
        return this.ce.getTurn() != 0;
    }

    /**
     * Permet de savoir si la case a été tiré
     * @param turn le tour oû la case a été tiré
     * @see CellEvent
     * @see CellEvent#setTurn(int)
     */
    public void getShot(int turn){
        setTurn(turn);
    }

    /**
     * Permet de savoir si c'est la case où se trouve le monstre
     * @return True si la monstre est présent, false sinon
     * @see CellEvent
     * @see CellEvent#isMonster()
     */
    public boolean isMonster(){
        return this.ce.isMonster();
    }

    /**
     * Permet de savoir si cette case est un mur
     * @return True si c'est un mur, false sinon
     * @see CellEvent
     * @see CellEvent#isWall()
     */
    public boolean isWall(){
        return this.ce.isWall();
    }

    /**
     * <p>Permet de savoir si cette case est vide</p>
     * @return True si elle est vide, false sinon
     * @see CellEvent
     * @see CellEvent#isEmpty()
     */
    public boolean isEmpty(){
        return this.ce.isEmpty();
    }

    /**
     * <p>Permet de savoir si cette case est la sortie</p>
     * @return True si c'est la sortie, False sinon.
     * @see CellEvent
     * @see CellEvent#isExit()
     */
    public boolean isExit(){
        return this.ce.isExit();
    }

}