package main.java.actors;

import java.util.ArrayList;
import java.util.List;
import main.java.Coordinate;
import main.java.strategy.HunterStrategy;


/**
 * <p>La classe qui initialise un chasseur.</p>
 * La classe Player permet de créer un chasseur avec un nom (celui du joueur) et une liste de coordonnées des cases tirées par le chasseur.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Hunter extends Player {
    /**
     * La liste des coordonnées sauvegarder des cases tirées par le chasseur
     * @see Coordinate
     * @see List
     * @see ArrayList
     */
    private List<Coordinate> bullet = new ArrayList<>();
    /**
     * La stratégie du chasseur
     */
    private HunterStrategy hunterStrategy = new HunterStrategy() ;

    /**
     * Constructeur de la classe Hunter
     * @param name le nom du joueur monstre
     * @see Coordinate
     * @see List
     * @see ArrayList
     */
    public Hunter(String name) {
        super(name);
    }

    /** 
     * Setter de la strategy du monstre (L'ia)
     * @param hunterStrategy la stratégie du monstre à utiliser
     */
    public void setHunterStrategy(HunterStrategy hunterStrategy) {
        this.hunterStrategy = hunterStrategy;
    }

    /**
     * Constructeur par défaut de la classe Hunter
     */
    public Hunter() {
        super();
    }

    /**
     * Permet de récupéré la liste de coordonée du chasseur
     * @return La liste des coordonnées des cases tirées par le chasseur
     */
    public List<Coordinate> getHunter() {
        return this.bullet;
    }

    /**
     * Permet de récupérer la statégie du chasseur
     * @return la stratégie du chasseur
     */
    public HunterStrategy getHunterStrategy() {
        return this.hunterStrategy;
    }

    /**
     * Permet de connaitre la taille de la liste des coordonnées tirées par le chasseur
     * @return La taille de la liste des coordonnées tirées par le chasseur
     */
    public int size(){
        return this.bullet.size();
    }

    /**
     * @param index L'index de la case tirée par le chasseur
     * @return La coordonnée de la case tirée par le chasseur à l'index donné en paramètre
     * @throws IndexOutOfBoundsException Si l'index donné est en dehors de la liste des coordonnées tirées par le chasseur, on retourne la dernière coordonnée tirée
     */
    public Coordinate getCoordinate(int index) {
        try {
            return this.bullet.get(index);
        } catch (IndexOutOfBoundsException e) {
            System.out.print(e.getMessage() +" : L'index donné est en dehors de la liste des coordonnées tirées par le chasseur, voici la derniere coordonnée tirée : ");
            return this.bullet.get(bullet.size() - 1);
        }
    }

    /**
     * @param coordinate la coordonnée à ajouter
     * @return si la coordonnée a bien été ajouter
     * @see Coordinate
     * @see Coordinate#isValid()
     */
    public boolean addCoordinate(Coordinate coordinate) {
        if(!coordinate.isValid()){
            throw new IllegalArgumentException("La coordonnée donnée n'est pas valide");
        }
        this.bullet.add(coordinate);
        return true;
    }

    /**
     * Permet de vide la liste des coordonnées tirées par le chasseur
     * @see List
     * @see ArrayList
     * @see List#clear()
     * @see List#isEmpty()
     * 
     */
    public void resetHunter(){
        if(!this.bullet.isEmpty()){
            System.out.println("La liste était déja vide");
        }
        this.bullet.clear();
        System.out.println("La liste est maintenant vide");
    }

    /**
     * @return Le nombre de cases tirées par le chasseur
     */
    public int getNbCoordinate() {
        return this.bullet.size();
    }

    /**
     * @return une chaine de caractère contenant le nom du chasseur et le nom de sa classe
     * @see Player#getName()
     * @see Class#getSimpleName()
     */
    @Override
    public String toString(){
        return super.toString() + " the " + this.getClass().getSimpleName();
    }

    /**
     * @return La dernier coordonée tirée par le chasseur, si elle existe, sinon null
     */
    public Coordinate getLastShoot(){
        if(getNbCoordinate() == 0){
            return null;
        }
        return this.bullet.get(this.bullet.size() - 1);
    }
}