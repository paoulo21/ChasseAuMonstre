package main.java.actors;

import java.util.ArrayList;
import java.util.List;

import main.java.Coordinate;
import main.java.strategy.MonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise un monstre.</p>
 * La classe Monstre permet de créer un monstre avec un nom (celui du joueur) et une liste de coordonnées des cases tirées par le chasseur.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Monster extends Player{

    /**
     * La liste des coordonnées listant les déplacements du monstre
     * @see ICoordinate
     * @see List
     * @see ArrayList
     */
    private List<Coordinate> history = new ArrayList<>();
    /**
     * La stratégie du chasseur
     */
    public MonsterStrategy monsterStrategy = new MonsterStrategy();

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
    public List<Coordinate> getMonsterList(){
        return this.history;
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
        return this.history.size();
    }

    /**
     * @param index L'index de la case où s'est déplacé le monstre
     * @return La coordonnée de la case où s'est déplacé le monstre à l'index donné en paramètre
     * @throws IndexOutOfBoundsException Si l'index donné est en dehors de la liste des coordonnées de déplacement du monstre, on retourne la dernière coordonnée de déplacement
     */
    public Coordinate getCoordinate(int index){
        try {
            return this.history.get(index - 1);
        }catch (IndexOutOfBoundsException oe){
            System.out.println("L'index donné est en dehors de la liste des coordonnées tirées par le chasseur, voici la derniere coordonnée tirée :");
            return this.history.get(size());
        }
    }

    /**
     * Permet d'ajouter une coordonnée à la liste à partir d'une coordonée
     * @param c la coordonée à ajouter
     */
    public void addCoordinate(Coordinate c){
        this.history.add(c);
    }

    /**
     * Permet d'ajouter une coordonées à la liste à partir du nb de ligne et de colonne
     * @param nbCols coordonée Y
     * @param nbRows coordonée X
     */
    public void addCoordinate(int nbCols, int nbRows){
        this.history.add(new Coordinate(nbRows, nbCols));
    }

    /**
     * Permet de vérifier si le monstre est déjà passé par la coordinate
     * @param coordinate la coordonée a vétifié
     * @return si la case est deja dans la liste
     */
    public boolean isPass(Coordinate coordinate){
        return this.history.contains(coordinate);
    }

    /**
     * Permet de vérifier si le monstre est déjà passé par la coordinate, à partir du nb de ligne et de colonne
     * (surcharge)
     * @see Monster#isPass(Coordinate)
     * @param nbCols la coordonée y
     * @param nbRows la coordonée x
     * @return si la case est deja dans la liste
     */
    public boolean isPass(int nbCols, int nbRows){
        return this.isPass(new Coordinate(nbRows, nbCols));
    }

    /**
     * @return une chaine de caractère contenant le nom du monstre et le nom de sa classe
     * @see Player#getName()
     * @see Class#getName()
     */
    @Override
    public String toString(){
        return super.toString() + " the " + this.getClass().getSimpleName();
    }

    /**
     * Permet de reinitialisé la liste du monstre en la vidant si elle contiens des valeurs
     */
    public void resetMonster(){
        if(this.history.isEmpty()){
            System.out.println("La liste était déja vide");
        }
        this.history.clear();
        System.out.println("La liste est maintenant vide");
    }

    /**
     * permet de savoir a quelle tour il est passer sur un coordonnée
     * @param coord la coordonnée a vérifier
     * @return le tour ou il est passer
     */
    public int getTurnPassed(Coordinate coord){
        int turn = 0;
        for (int i = 0; i < history.size(); i++) {
            if (coord.equals(history.get(i)))
                turn = i;
        }
        return turn;
    }

    
}