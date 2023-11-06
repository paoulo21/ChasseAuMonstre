package main.java;

import java.util.Scanner;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui gere la startégie du monstre.</p>
 * @see IMonsterStrategy
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class MonsterStrategy implements IMonsterStrategy{

    /**
     * la vue du monstre
     */
    private boolean[][] view;

    @Override
    public ICoordinate play() {
        Scanner sc = new Scanner(System.in);
        int x;
        int y;
        System.out.println("Saisissez la coordonée de la case où vous souhaitez vous déplacez (une par une):");
        x = sc.nextInt();
        y = sc.nextInt();
        Coordinate c = new Coordinate(x,y);
        return c;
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