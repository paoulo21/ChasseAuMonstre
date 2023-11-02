package main.java;

import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

public class Game {
    protected TreeMap<Coordinate, Cell> jeuTreeMap = new TreeMap<>();
    private Monster monster;
    private Hunter hunter;
    private final static int MAX_X = 3;
    private final static int MAX_Y = 3;

    public Game(Coordinate x, Coordinate y, Monster monster, Hunter hunter) {
        this.monster = monster;
        this.hunter = hunter;
    }

    public Game(Monster monster, Hunter hunter) {
        this.monster = monster;
        this.hunter = hunter;
    }

    public Game() {
        this.monster = new Monster();
        this.hunter = new Hunter();
    }

    public TreeMap<Coordinate, Cell> getjeuTreeMap() {
        return this.jeuTreeMap;
    }

    public Cell getCell(int x, int y){
        return this.jeuTreeMap.get(new Coordinate(x, y));
    }

    public Monster getMonster() {
        return this.monster;
    }

    public Hunter getHunter() {
        return this.hunter;
    }

    public static int getMaxX() {
        return MAX_X;
    }

    public static int getMaxY() {
        return MAX_Y;
    }

    public void initializeBoard(){
        for(int x=0;x<3;x++){
            for(int y=0;y<3;y++){
                Coordinate c = new Coordinate(x, y);
                this.jeuTreeMap.put(c, new Cell('E', new CellEvent(c, CellInfo.EMPTY)));
            }
        }
    }

    public void play(){
        Monster j1 = new Monster("Illies");
        Hunter j2 = new Hunter("Hocine");
        Game g1 = new Game(j1, j2);
        g1.initializeBoard();
        
    }

    public static void main(String[] args) {
        Game g1 = new Game();
        g1.initializeBoard();
    }
}
