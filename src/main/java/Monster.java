package main.java;

import java.util.ArrayList;
import java.util.List;

public class Monster extends Player{

    //Liste des coordonées listant les déplacement du monstre
    private List<Coordinate> monster = new ArrayList<>();
    //private MonsterStrategy monsterStrategy = new MonsterStrategy();

    //Créer un Monstre avec un nom
    public Monster(String name) {
        super(name);
    }

    //Créer un Monstre sans un nom (par défaut invité)
    public Monster() {
        super();
    }

    //Permet de retouner la liste des coordonnées
    public List<Coordinate> getMonsterList(){
        return this.monster;
    }

    //Permet de retourner la taille de la liste de coordonées
    public int size(){
        return this.monster.size();
    }

    //Permet de retourner un élement de la liste de coordonées à l'indice index
    public Coordinate getCoordinate(int index){
        try {
            return this.monster.get(index);
        }catch (IndexOutOfBoundsException oe){
            System.out.println("L'index donné est en dehors de la liste des coordonnées tirées par le chasseur, voici la derniere coordonnée tirée :");
            return this.monster.get(size());
        }
    }

    //Permet d'ajouter une coordonnée à la liste à partir d'une coordonée
    public void addCoordinate(Coordinate coordinate){
        this.monster.add(coordinate);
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
        return this.getName() + ":  le monstre ";
    }
    
}