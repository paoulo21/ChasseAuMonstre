package main.java;

import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;

/**
 * <p>La classe qui initialise une partie</p>
 * La classe Game permet de gérer une partie
 * @see Subject
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Game extends Subject{
    /**
     *
     */
    protected TreeMap<Coordinate, Cell> jeuTreeMap = new TreeMap<>();
    /**
     * Le monstre
     */
    private Monster monster;
    /**
     * Le chasseur
     */
    private Hunter hunter;
    private final static int MAX_X = 3;
    private final static int MAX_Y = 3;
    private int sizeX;
    private int sizeY;
    public static boolean isTurnHunter = true;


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
        initializeBoard();
    }

    public Game(int taille){
        this.sizeX = taille;
        this.sizeY = taille;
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

    public int getSizeX() {
        return sizeX;
    }
    public int getSizeY() {
        return sizeY;
    }

    public void initializeBoard(int rows, int cols){
        for(int x=0;x<rows;x++){
            for(int y=0;y<cols;y++){
                Coordinate c = new Coordinate(x, y);
                this.jeuTreeMap.put(c, new Cell('E', new CellEvent(c, CellInfo.EMPTY)));
            }
        }
        Random r = new Random();
        int xx = r.nextInt(rows);
        int yy = r.nextInt(rows);
        int i = 0;
        this.jeuTreeMap.get(new Coordinate(xx, yy)).set('X', CellInfo.EXIT);
        xx = r.nextInt(rows);
        yy = r.nextInt(rows);
        while(i==0){
            if(this.jeuTreeMap.get(new Coordinate(xx, yy)).getInfoCell() != CellInfo.EXIT){
                this.jeuTreeMap.get(new Coordinate(xx, yy)).set('M', CellInfo.MONSTER);
                i++;
            }
        }
        i = 0;
        while(i<rows){
            xx = r.nextInt(rows);
            yy = r.nextInt(rows);
            Coordinate c1 = new Coordinate(xx, yy);
            if(this.jeuTreeMap.get(c1).getInfoCell() != CellInfo.WALL && this.jeuTreeMap.get(c1).getInfoCell() != CellInfo.EXIT && this.jeuTreeMap.get(c1).getInfoCell() != CellInfo.MONSTER){
                this.jeuTreeMap.get(c1).set('W', CellInfo.WALL);
                i++;
            }
        } 
    }

    public void initializeBoard(){
        this.initializeBoard(MAX_X, MAX_Y);
    }

    public Coordinate isMonster(){
        int x=0;
        int y=0;
        while(true){
            Coordinate c = new Coordinate(x, y);
            if(this.jeuTreeMap.get(c).isMonster()){
                return c;
            }
            y++;
            if(y>3){
                y = 0;
                x++;
            }
        }
    }

    public Coordinate getMonsterCoordinate(){
        for (int i = 0; i < this.sizeX; i++) {
            for (int j = 0; j < this.sizeY; j++) {
                if (this.getCell(i, j).getInfoCell() == CellInfo.MONSTER) {
                    return new Coordinate(i,j);
                }
            }
        }
        return null;
    }

    public void playMonster(){
        boolean move = false;
        while(!move){
            ICoordinate c = this.monster.getMonsterStrategy().play();
            if(this.jeuTreeMap.get(c) != null && this.jeuTreeMap.get(c).getInfoCell() != CellInfo.WALL){
                this.jeuTreeMap.get(this.isMonster()).set('E', CellInfo.EMPTY);
                this.jeuTreeMap.get(c).set('M', CellInfo.MONSTER);
                this.monster.addCoordinate(c);
                move = true;
                

            }
        }
    }
    public void notifyMonsterMove(){
        notifyObservers();
        if (isTurnHunter) {
            isTurnHunter = false;
        }else{
            isTurnHunter = true;
        }
    }

    public void play(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Saisissez le nombre de ligne : ");
        int xP = sc.nextInt();
        sizeX = xP;
        System.out.println("Saisissez le nombre de colonne : ");
        int yP = sc.nextInt();
        sizeY = yP;
        this.initializeBoard(xP,yP);
        for(int x=0;x<xP;x++){
            for(int y = 0; y<yP;y++){
                System.out.println(this.jeuTreeMap.get(new Coordinate(x, y)).toString());
            }
        }
        playMonster();
        for(int x=0;x<xP;x++){
            for(int y = 0; y<yP;y++){
                System.out.println(this.jeuTreeMap.get(new Coordinate(x, y)).toString());
            }
        }
    }

    public static void main(String[] args) {
        Monster j1 = new Monster("Illies");
        Hunter j2 = new Hunter("Hocine");
        Game g1 = new Game(j1, j2);
        g1.play();
    }
}
