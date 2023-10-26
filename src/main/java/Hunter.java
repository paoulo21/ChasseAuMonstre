package main.java;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>La classe qui initialise un chasseur.</p>
 * La classe Player permet de créer un chasseur avec un nom (celui du joueur) et une liste de coordonnées des cases tirées par le chasseur.
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Hunter extends Player {
    /**
     * La liste des coordonnées sauvegarder des cases tirées par le chasseur
     * @see Coordinate
     * @see List
     * @see ArrayList
     */
    protected List<Coordinate> listCoord ;
    private HunterStrategy hunterStrategy ;

    /**
     * Constructeur de la classe Hunter
     * @see Coordinate
     * @see List
     * @see ArrayList
     */
    public Hunter() {
        super();
        this.listCoord = new ArrayList<Coordinate>();
        this.hunterStrategy = new HunterStrategy();
    }

    /**
     * @return La liste des coordonnées des cases tirées par le chasseur
     */
    public List<Coordinate> getListCoord() {
        return this.listCoord;
    }

    /**
     * @param index L'index de la case tirée par le chasseur
     * @return La coordonnée de la case tirée par le chasseur à l'index donné en paramètre
     * @throws IndexOutOfBoundsException Si l'index donné est en dehors de la liste des coordonnées tirées par le chasseur, on retourne la dernière coordonnée tirée
     */
    public Coordinate getCoordinate(int index) {
        try {
            return this.listCoord.get(index);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("L'index donné est en dehors de la liste des coordonnées tirées par le chasseur, voici la derniere coordonnée tirée :");
            return this.listCoord.get(listCoord.size() - 1);
        }
    }

    
    /**
     * @return une chaine de caractère contenant le nom du chasseur et le nom de sa classe
     */

    public String toString(){
        return super.getName() + " the  " + this.getClass().getName();
    }

}
