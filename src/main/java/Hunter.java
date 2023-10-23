package main.java;

import java.util.ArrayList;
import java.util.List;

public class Hunter extends Player {
    /**
     * La liste des coordonnées sauvegarder des cases tirées par le chasseur
     */
    private List<Coordinate> listCoord = new ArrayList<Coordinate>();

    public Hunter(String name, List<Coordinate> listCoord) {
        super(name);
        this.listCoord = listCoord;
    }

    public Hunter(List<Coordinate> listCoord) {
        this.listCoord = listCoord;
    }
    
    public Hunter() {
        super("Invité");
        this.listCoord = new ArrayList<Coordinate>();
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
