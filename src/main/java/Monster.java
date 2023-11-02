package main.java;

import java.util.ArrayList;
import java.util.List;

import fr.univlille.iutinfo.cam.player.perception.ICoordinate;


/**
 * <p>La classe qui initialise un chasseur.</p>
 * La classe Player permet de créer un chasseur avec un nom (celui du joueur) et une liste de coordonnées des cases tirées par le chasseur.
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Monster extends Player{

    /**
     * La liste des coordonnées listant les déplacements du monstre
     * @see ICoordinate
     * @see List
     * @see ArrayList
     */

    private List<ICoordinate> monster = new ArrayList<>();
    /**
     * La stratégie du chasseur
     */
    private MonsterStrategy monsterStrategy = new MonsterStrategy() ;

    /**
     * Constructeur de la classe Monster avec un argument
     * @see ICoordinate
     * @see List
     * @see ArrayList
     */
    public Monster(String name) {
        super(name);
    }

    /**
     * Constructeur de la classe Monster sans argument (par défaut invité)
     * 
     */
    public Monster() {
        super();
    }

    /**
     * @return La liste des coordonnées des déplacements du monstre
     */
    public List<ICoordinate> getMonsterList(){
        return this.monster;
    }

    public MonsterStrategy getMonsterStrategy(){
        return this.monsterStrategy;
    }

    //Permet de retourner la taille de la liste de coordonées
    public int size(){
        return this.monster.size();
    }

    /**
     * @param index L'index de la case où s'est déplacé le monstre
     * @return La coordonnée de la case où s'est déplacé le monstre à l'index donné en paramètre
     * @throws IndexOutOfBoundsException Si l'index donné est en dehors de la liste des coordonnées de déplacement du monstre, on retourne la dernière coordonnée de déplacement
     */
    public ICoordinate getCoordinate(int index){
        try {
            return this.monster.get(index);
        }catch (IndexOutOfBoundsException oe){
            System.out.println("L'index donné est en dehors de la liste des coordonnées tirées par le chasseur, voici la derniere coordonnée tirée :");
            return this.monster.get(size());
        }
    }

    //Permet d'ajouter une coordonnée à la liste à partir d'une coordonée
    public void addCoordinate(ICoordinate c){
        this.monster.add(c);
    }

    //Permet d'ajouter une coordonées à la liste à partir du nb de ligne et de colonne
    public void addCoordinate(int nbCols, int nbRows){
        this.monster.add(new Coordinate(nbRows, nbCols));
    }

    //Permet de vérifier si le monstre est déjà passé par la coordinate
    public boolean estPasse(Coordinate coordinate){
        return this.monster.contains(coordinate);
    }

    //Permet de vérifier si le monstre est déjà passé par la coordinate, à partir du nb de ligne et de colonne
    public boolean estPasse(int nbCols, int nbRows){
        return this.monster.contains(new Coordinate(nbRows, nbCols));
    }

    public String toString(){
        return this.getName() + " : the monster";
    }

    public void resetMonster(){
        if(!this.monster.isEmpty()){
            System.out.println("La liste était déja vide");
        }
        this.monster.clear();
        System.out.println("La liste est maintenant vide");
    }
    
}