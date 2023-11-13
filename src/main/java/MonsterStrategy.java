package main.java;

import java.util.Scanner;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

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

    @Override
    public Coordinate play() {
        //int x = g.getMonster().;
        return new Coordinate(1,1);
       /* Scanner sc = new Scanner(System.in);
        int x;
        int y;
        System.out.println("Saisissez la coordonée de la case où vous souhaitez vous déplacez (une par une):");
        x = sc.nextInt();
        y = sc.nextInt();
        Coordinate c = new Coordinate(x,y);
        return c;*/ 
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