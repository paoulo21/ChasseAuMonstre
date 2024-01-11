package main.java;

import java.io.Serializable;

import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise des coordonées</p>
 * La classe Coordinate permet de créer des coordonnées.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Coordinate implements ICoordinate,Comparable<Coordinate>,Serializable {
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
    public boolean isValid() throws IndexOutOfBoundsException{
        return this.x >=0 && this.y >= 0 ;
    }

    @Override
    public String toString() {
        String res ="";
        if(!this.isValid()){
            res = res + "INVALID ";
        }
        return res + "Coordinate : " + this.getXY() + " | X = " + this.getRow() + " | " + "Y = " + this.getCol();
    
    }

    /**
     * Permet de comparer 2 Coordinate entre elle
     * @param other l'autre coordonnée à comparer
     * @return -1 si this est plus petit que other, 1 si this est plus grand que other, 0 si this est égale à other
     */
    public int compareTo(Coordinate other) {

        if (this.x < other.x) {
            return -1;
        } else if (this.x > other.x) {
            return 1;
        } else {

            if (this.y < other.y) {
                return -1;
            } else if (this.y > other.y) {
                return 1;
            } else {
                return 0; 
            }
        }
    }
    

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Coordinate other = (Coordinate) obj;
        if (x != other.x)
            return false;
        if (y != other.y)
            return false;
        return true;
    }

}