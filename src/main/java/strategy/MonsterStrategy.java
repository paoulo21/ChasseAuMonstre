package main.java.strategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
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
    private Game g;
    private Map<Integer,Coordinate> parcours = new HashMap<>();

    @Override
    public Coordinate play() {
        return new Coordinate(1,1);
    }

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
                        if(!presentTab(wall, new Coordinate(startMonster.getRow() + 1, startMonster.getCol()))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() + 1, startMonster.getCol()));
                        }
                    }else if(diffRow > 0){
                        if(!presentTab(wall, new Coordinate(startMonster.getRow() - 1, startMonster.getCol()))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow() - 1, startMonster.getCol()));
                        }
                    }
                }else if(diffCol != 0){
                    if(diffCol < 0){
                        if(!presentTab(wall, new Coordinate(startMonster.getRow(), startMonster.getCol() + 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() + 1));
                        }
                    }else if(diffCol > 0){
                        if(!presentTab(wall, new Coordinate(startMonster.getRow(), startMonster.getCol() - 1))){
                            this.parcours.put(this.parcours.size(),new Coordinate(startMonster.getRow(), startMonster.getCol() - 1));
                        }
                    }
                }
            } 
        }
    }

    public boolean presentTab(List<Coordinate> tab, Coordinate elem){
        for(int i=0; i<tab.size(); i++){
            if(tab.get(i).equals(elem)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void update(ICellEvent arg0) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void initialize(boolean[][] arg0) {
        this.view = arg0;
    }
    
}