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
     * Le plateau de jeu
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
    /**
     * La taille X maximum du plateau
     */
    private static final int MAX_X = 3;
    /**
     * La taille Y maximum du plateau
     */
    private static final int MAX_Y = 3;
    /**
     * La taille X du plateau
     */
    private int sizeX;
    /**
     * La taille Y du plateau
     */
    private int sizeY;
    /**
     * Si c'est le tour du chasseur (par défaut c'est le tour du chasseur)
     */
    private static boolean isTurnHunter = true;

    /**
     * Constructeur avec des paramètres
     * @param x la taille X du plateau
     * @param y la taille Y du plateau
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(Coordinate x, Coordinate y, Monster monster, Hunter hunter) {
        this.monster = monster;
        this.hunter = hunter;
    }

    /**
     * Constructeur avec des paramètres
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(Monster monster, Hunter hunter) {
        this.monster = monster;
        this.hunter = hunter;
    }

    /**
     * Constructeur par défaut
     */
    public Game() {
        this.monster = new Monster();
        this.hunter = new Hunter();
        initializeBoard();
    }

    /** 
     * Constructeur avec un paramètre taille
     * @param taille la taille du plateau
     */
    public Game(int taille){
        this.sizeX = taille;
        this.sizeY = taille;
    }

    /**
     * Permet de récupérer le plateau de jeu
     * @return le plateau de jeu
     */
    public TreeMap<Coordinate, Cell> getjeuTreeMap() {
        return this.jeuTreeMap;
    }

    /**
     * Permet de récupérer une cellule au coordonnée x et y donnée
     * @param x la coordonnée X
     * @param y la coordonnée Y
     * @return la cellule
     */
    public Cell getCell(int x, int y){
        return this.jeuTreeMap.get(new Coordinate(x, y));
    }

    /**
     * Permet de récupérer le monstre
     * @return le monstre
     */
    public Monster getMonster() {
        return this.monster;
    }

    /**
     * Permet de récupérer le chasseur
     * @return le chasseur
     */
    public Hunter getHunter() {
        return this.hunter;
    }

    /**
     * Permet de récupérer la taille X maximum du plateau
     * @return la taille X maximum du plateau
     */
    public static int getMaxX() {
        return MAX_X;
    }

    /**
     * Permet de récupérer la taille Y maximum du plateau
     * @return la taille Y maximum du plateau
     */
    public static int getMaxY() {
        return MAX_Y;
    }

    /**
     * Permet de récupérer la taille X du plateau
     * @return la taille X du plateau
     */
    public int getSizeX() {
        return this.sizeX;
    }
    /**
     * Permet de récupérer la taille Y du plateau
     * @return la taille Y du plateau
     */
    public int getSizeY() {
        return this.sizeY;
    }

    /**
     * Permet de récupérer si c'est le tour du chasseur
     * @return si c'est le tour du chasseur
     */
    public static boolean getIsTurnHunter() {
        return Game.isTurnHunter;
    }

    /**
     * Successeur de isTurnHunter
     * @param isTurnHunter le changement de tour
     */
    public static void setTurnHunter(boolean isTurnHunter) {
        Game.isTurnHunter = isTurnHunter;
    }

    /**
     * Permet d'intialiser le plateau
     * @param rows le nombre de ligne
     * @param cols le nombre de colonne
     */
    public void initializeBoard(int rows, int cols){
        for(int x=0;x<rows;x++){
            for(int y=0;y<cols;y++){
                Coordinate coord = new Coordinate(x, y);
                this.jeuTreeMap.put(coord, new Cell('E', new CellEvent(coord, CellInfo.EMPTY)));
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

    /**
     * <p>La méthode qui permet d'initialiser le plateau par défaut</p>
     */
    public void initializeBoard(){
        this.initializeBoard(MAX_X, MAX_Y);
    }

    /**
     * <p>La méthode qui permet de savoir si le monstre est présent sur le plateau</p>
     * @return la coordonnée du monstre
     */
    public Coordinate isMonster(){
        int x=0;
        int y=0;
        while(true){
            Coordinate coord = new Coordinate(x, y);
            if(this.jeuTreeMap.get(coord).isMonster()){
                return coord;
            }
            y++;
            if(y>3){
                y = 0;
                x++;
            }
        }
    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @return la coordonnée du monstre
     */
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

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @param args le CellInfo
     * @return la coordonnée du CellInfo
     */
    public Coordinate getCoordinateCellInfo(CellInfo c){
        for (int i = 0; i < this.sizeX; i++) {
            for (int j = 0; j < this.sizeY; j++) {
                if (this.getCell(i, j).getInfoCell() == c) {
                    return new Coordinate(i,j);
                }
            }
        }
        return null;
    }


    public boolean isWin(Monster m){
        if (this.getCoordinateCellInfo(CellInfo.MONSTER).equals(CellInfo.EXIT)) {
            return true;
        }
        return false;
    }


    /*public boolean isWin(Hunter h){
        if (this.getCoordinateCellInfo(CellInfo.MONSTER).equals(CellInfo.EXIT)) {
            return true;
        }
        return false;
    }*/

    /**
     * <p>La méthode qui permet de jouer le monstre</p>
     */
    public void playMonster(){
        boolean move = false;
        while(!move){
            ICoordinate iCoord = this.monster.getMonsterStrategy().play();
            if(this.jeuTreeMap.get(iCoord) != null && this.jeuTreeMap.get(iCoord).getInfoCell() != CellInfo.WALL){
                this.jeuTreeMap.get(this.isMonster()).set('E', CellInfo.EMPTY);
                this.jeuTreeMap.get(iCoord).set('M', CellInfo.MONSTER);
                this.monster.addCoordinate(iCoord);
                move = true;
                

            }
        }
    }
    /**
     * <p>La méthode qui permet de notifier le déplacement du monstre au chasseur</p>
     */
    public void notifyMonsterMove(){
        notifyObservers();
        if (isTurnHunter) {
            isTurnHunter = false;
        }else{
            isTurnHunter = true;
        }
    }



    /**
     * <p>La méthode qui permet de jouer</p>
     * Cette méthode permet de jouer en demandant au joueur de saisir le nombre de ligne et de colonne pour initialiser le plateau
     */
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




    /**
     * <p>Programme principal</p>
     * @param args les arguments
     */
    public static void main(String[] args) {
        Monster j1 = new Monster("Illies");
        Hunter j2 = new Hunter("Hocine");
        Game g1 = new Game(j1, j2);
        g1.play();
    }
}
