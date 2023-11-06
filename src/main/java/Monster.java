package main.java;

import java.util.ArrayList;
import java.util.List;

import fr.univlille.iutinfo.cam.player.perception.ICoordinate;


/**
 * <p>La classe qui initialise un monstre.</p>
 * La classe Monstre permet de créer un monstre avec un nom (celui du joueur) et une liste de coordonnées des cases tirées par le chasseur.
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
     * @param name le nom du joueur monstre
     * @see ICoordinate
     * @see List
     * @see ArrayList
     */
    public Monster(String name) {
        super(name);
    }

    /**
     * Constructeur de la classe Monster sans argument (par défaut invité)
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

    /**
     * @return la stratégie du monstre
     */
    public MonsterStrategy getMonsterStrategy(){
        return this.monsterStrategy;
    }

    /**
     * @return la taille de la liste des coordonées
     */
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

    /**
     * Permet d'ajouter une coordonnée à la liste à partir d'une coordonée
     * @param c la coordonée à ajouter
     */
    public void addCoordinate(ICoordinate c){
        this.monster.add(c);
    }

    /**
     * Permet d'ajouter une coordonées à la liste à partir du nb de ligne et de colonne
     * @param nbCols coordonée Y
     * @param nbRows coordonée X
     */
    public void addCoordinate(int nbCols, int nbRows){
        this.monster.add(new Coordinate(nbRows, nbCols));
    }

    /**
     * Permet de vérifier si le monstre est déjà passé par la coordinate
     * @param coordinate la coordonée a vétifié
     * @return si la case est deja dans la liste
     */
    public boolean estPasse(Coordinate coordinate){
        return this.monster.contains(coordinate);
    }

    /**
     * Permet de vérifier si le monstre est déjà passé par la coordinate, à partir du nb de ligne et de colonne
     * (surcharge)
     * @see Monster#estPasse(Coordinate)
     * @param nbCols la coordonée y
     * @param nbRows la coordonée x
     * @return si la case est deja dans la liste
     */
    public boolean estPasse(int nbCols, int nbRows){
        return this.estPasse(new Coordinate(nbRows, nbCols));
    }

    public String toString(){
        return this.getName() + " : the monster";
    }

    /**
     * Permet de reinitialisé la liste du monstre en la vidant si elle contiens des valeurs
     */
    public void resetMonster(){
        if(this.monster.isEmpty()){
            System.out.println("La liste était déja vide");
        }
        this.monster.clear();
        System.out.println("La liste est maintenant vide");
    }
    
}