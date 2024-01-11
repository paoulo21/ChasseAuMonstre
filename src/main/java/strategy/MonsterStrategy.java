package main.java.strategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import main.java.Coordinate;
import main.java.Game;

/**
 * <p>La classe qui gere la startégie du monstre.</p>
 * @see IMonsterStrategy
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class MonsterStrategy implements IMonsterStrategy{

    /**
     * la vue du monstre
     */
    private boolean[][] view;
    /**
     * le jeu
     */
    public Game game;
    /**
     * le parcour du monstre
     */
    private Map<Integer,Coordinate> parcours = new HashMap<>();

    /**
     * <p>Le constructeur de la classe MonsterStrategy</p>
     * @param game le jeu
     * @see Game
     * @see MonsterStrategy
     * @see MonsterStrategy#initParcoursInter()
     */
    public MonsterStrategy(Game game){
        this.game = game;
        this.initParcoursInter();
    }

    /**
     * <p>Le constructeur par défaut de la classe MonsterStrategy</p>
     */
    public MonsterStrategy(){}

    /**
     * <p>La méthode qui permet de renvoyer la prochiane coordonée de déplacement de l'IA du monstre en mode facile</p>
     * @return la coordonée du prochain déplacement du monstre, si le monstre ne peut pas se déplacer, la méthode renvoie null
     * @see Coordinate
     */
    public Coordinate initParcoursEasy(){
        List<Coordinate> wall = this.game.getWallCoordinate();
        Coordinate startMonster = this.game.getMonsterCoordinate();
        Random r = new Random();
        int i;
        i = r.nextInt(4);
        if(i == 0 && !wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol()))){
            return new Coordinate(startMonster.getRow() + 1, startMonster.getCol());
        }else if(i == 1 && !wall.contains(new Coordinate(startMonster.getRow() , startMonster.getCol() + 1))){
            return new Coordinate(startMonster.getRow() , startMonster.getCol() + 1);
        }else if(i == 2 && !wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol()))){
            return new Coordinate(startMonster.getRow() - 1, startMonster.getCol());
        }else if(i == 3 && !wall.contains(new Coordinate(startMonster.getRow(), startMonster.getCol() - 1))){
            return new Coordinate(startMonster.getRow(), startMonster.getCol() - 1);
        }
        return null;     
    }


    /**
     * <p>La méthode qui permet d'initialiser une liste de coordonée qui représente le parcours de l'IA du monstre en mode intermédiaire</p>
     */
    public void initParcoursInter(){
        boolean complete = false;
        List<Coordinate> wall = this.game.getWallCoordinate();
        Coordinate exit = this.game.whereExit();
        Coordinate startMonster = this.game.getMonsterCoordinate();
        this.parcours.put(0, startMonster);
        int diffRow = 0;
        int diffCol = 0;
        while(!complete){
            startMonster = this.parcours.get(this.parcours.size() - 1);
            if(startMonster.equals(exit)){
                complete = true;
            }else{
                diffRow = startMonster.getRow() - exit.getRow();
                diffCol = startMonster.getCol() - exit.getCol();
                if(diffRow != 0){
                    if(diffRow < 0){
                        if(!wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol()))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol()));
                        }else if(diffCol < 0){
                            if(!wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() + 1))){
                                this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol() + 1));
                            }
                        }else if(diffCol > 0){
                            if(!wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() - 1))){
                                this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol() - 1));
                            }
                        }
                    }else if(diffRow > 0){
                        if(!wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol()))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol()));
                        }else if(diffCol < 0){
                            if(!wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() + 1))){
                                this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol() + 1));
                            }
                        }else if(diffCol > 0){
                            if(!wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() - 1))){
                                this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol() - 1));
                            }
                        }
                    }
                }else if(diffCol != 0){
                    if(diffCol < 0){
                        if(!wall.contains(new Coordinate(startMonster.getRow(), startMonster.getCol() + 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() + 1));
                        }else if(!wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() + 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1 , startMonster.getCol() + 1));
                        }else if(!wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() + 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1 , startMonster.getCol() + 1));
                        }
                    }else if(diffCol > 0){
                        if(!wall.contains(new Coordinate(startMonster.getRow(), startMonster.getCol() - 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() - 1));
                        }else if(!wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() - 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1 , startMonster.getCol() - 1));
                        }else if(!wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() - 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1 , startMonster.getCol() - 1));
                        }
                    }
                }
            } 
        }
        this.parcours.remove(0);
    }


    /**
     * <p>La méthode qui permet d'initialiser une liste de coordonée qui représente le parcours de l'IA du monstre en mode compliqué</p>
     */
    public void initParcoursComp(){
    }

    /**
     * <p>La méthode qui va envoyer la coordonées de déplacement du monstre</p>
     * @return la coordonée du prochain déplacement du monstre
     */
    public Coordinate play() {
        Coordinate c = this.parcours.get(1);
        this.parcours.remove(c);
        return c;
        //return initParcoursEasy() ;
    }

    /**
     * <p>La méthode qui met à jour la vue de l'IA</p>
     * @param arg0 l'événement de la cellule
     */
    @Override
    public void update(ICellEvent arg0) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    /**
     * <p>La méthode qui initialise la vue du monstre</p>
     * @param arg0 la vue du monstre
     */
    @Override
    public void initialize(boolean[][] arg0) {
        this.view = arg0;
    }

    /**
     * Permet de recuperer le parcour que va emprinter le monstre
     * @return le parcour du monstre
     */
    public Map<Integer, Coordinate> getParcours(){
        return this.parcours;
    }
    
}