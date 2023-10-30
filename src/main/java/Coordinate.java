package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise des coordonées</p>
 * La classe Coordinate permet de créer des coordonnées.
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Coordinate implements ICoordinate{
    /**
     * La coordonnée X
     */
    private int x;
    /**
     * La coordonnée Y
     */
    private int y;
    
    /**
     * Constructeur de la classe Coordinate
     * @param x la coordonnée X
     * @param y la coordonnée Y
     */
    public Coordinate(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Constructeur par défaut de la classe Coordinate (pas utilisé)
     */
    private Coordinate(){
        this(-1, -1);
    }

    /**
     * Constructeur de la classe Coordinate (pas utilisé)
     * @param xOrY la coordonnée X ou Y
     */
    public Coordinate(int xOrY){
        this();
    }
    
    /**
     * @return la coordonnée X sous forme de String
     */
    public int getRow(){
        return this.x;
    }

    /**
     * @return la coordonnée Y sous forme de String
     */
    public int getCol(){
        return this.y;
    }
    
    /**
     * @return les coordonnées sous forme de String
     */
    public String getXY(){
        return this.x +"/"+ this.y;
    }

    /**
     * @return true si les coordonnées sont valides, false sinon
     */
    public boolean isValid(){
        return this.x >= 0 && this.y >= 0;
    }

    @Override
    public String toString() {
        return "Coordinate : " + this.getXY() + "\n" +"X = " + this.getRow() + "\n" + "Y = " + this.getCol();
    }
}