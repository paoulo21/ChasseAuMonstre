package main.java.strategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public Game g;
    private Map<Integer,Coordinate> parcours = new HashMap<>();

    public MonsterStrategy(Game g){
        this.g = g;
        this.initParcours();
    }

    public MonsterStrategy(){
        
    }

    /**
     * <p>La méthode qui permet d'initialiser une liste de coordonée qui représente le parcours de l'IA du monstre en mode intermédiaire</p>
     */
    public void initParcours(){
        boolean complete = false;
        List<Coordinate> wall = this.g.getWallCoordinate();
        Coordinate exit = this.g.whereExit();
        Coordinate startMonster = this.g.getMonsterCoordinate();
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
     * <p>La méthode qui permet d'initialiser une liste de coordonée qui représente le parcours de l'IA du monstre en mode facile</p>
     */
    public void initParcoursEasy(){
        boolean complete = false;
        List<Coordinate> wall = this.g.getWallCoordinate();
        Coordinate exit = this.g.whereExit();
        Coordinate startMonster = this.g.getMonsterCoordinate();
        this.parcours.put(0, startMonster);
        while(!complete){
            startMonster = this.parcours.get(this.parcours.size() - 1);
            if(startMonster.equals(exit)){
                complete = true;
            }else{
                if((startMonster.getCol() + 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow(), startMonster.getCol() + 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() + 1));
                }else if((startMonster.getCol() - 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow(), startMonster.getCol() - 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() - 1));
                }else if((startMonster.getRow() - 1) <= this.g.getSizeX() && !wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol()))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol()));
                }else if((startMonster.getRow() + 1) <= this.g.getSizeX() && !wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol()))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol()));
                }else if((startMonster.getRow() - 1) <= this.g.getSizeX() && (startMonster.getCol() - 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() - 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol() - 1));
                }else if((startMonster.getRow() - 1) <= this.g.getSizeX() && (startMonster.getCol() + 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow() - 1, startMonster.getCol() + 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol() + 1));
                }else if((startMonster.getRow() + 1) <= this.g.getSizeX() && (startMonster.getCol() - 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() - 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol() - 1));
                }else if((startMonster.getRow() + 1) <= this.g.getSizeX() && (startMonster.getCol() + 1) <= this.g.getSizeY() && !wall.contains(new Coordinate(startMonster.getRow() + 1, startMonster.getCol() + 1))){
                    this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol() + 1));
                }
            }
        }
        this.parcours.remove(0);
    }

    /**
     * <p>La méthode qui va envoyer la coordonées de déplacement du monstre</p>
     * @return la coordonée du prochain déplacement du monstre
     */
    public Coordinate play() {
        Coordinate c = this.parcours.get(1);
        this.parcours.remove(c);
        return c ;
    }

    /**
     * <p>La méthode qui met à jour la vue de l'IA</p>
     */
    @Override
    public void update(ICellEvent arg0) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    /**
     * <p>La méthode qui initialise la vue du monstre</p>
     */
    @Override
    public void initialize(boolean[][] arg0) {
        this.view = arg0;
    }

    public Map<Integer, Coordinate> getParcours(){
        return this.parcours;
    }
    
}