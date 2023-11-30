package main.java;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;

import main.java.Exception.HunterWonException;
import main.java.Exception.MonsterWonException;
import main.java.actors.Hunter;
import main.java.actors.Monster;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui initialise une partie</p>
 * La classe Game permet de gérer une partie
 * @see Subject
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Game extends Subject{

    /**
     * Le plateau de jeu
     * @see TreeMap
     */
    protected TreeMap<Coordinate, Cell> gameTreeMap = new TreeMap<>();
    /**
     * Le monstre
     * @see Monster
     */
    private Monster monster;
    /**
     * Le chasseur
     * @see Hunter
     */
    private Hunter hunter;
    /**
     * La taille X par défaut du plateau
     */
    private static final int DEF_SIZE_X = 5;
    /**
     * La taille Y par défaut du plateau
     */
    private static final int DEF_SIZE_Y= 5;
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
    private static boolean isTurnHunter = false;
    /**
     * Le tour actuel de la partie
     */
    private int turn;
    private boolean winMonster = false;
    protected static boolean extraMove;

    /**
     * Constructeur avec des paramètres
     * @param x la taille X du plateau
     * @param y la taille Y du plateau
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(int x, int y, Monster monster, Hunter hunter) {
        if(x < DEF_SIZE_X){
            this.sizeX = DEF_SIZE_X;
        }else{
            this.sizeX = x;
        }
        if(x < DEF_SIZE_X){
            this.sizeY = DEF_SIZE_Y;
        }else{
            this.sizeY = y;
        }
        this.monster = monster;
        this.hunter = hunter;
        turn = 1;
    }

    /**
     * Constructeur avec des paramètres
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(Monster monster, Hunter hunter) {
        this(DEF_SIZE_X,DEF_SIZE_Y,monster,hunter);
    }

    /**
     * Constructeur par défaut
     */
    public Game() {
        this(DEF_SIZE_X,DEF_SIZE_Y,new Monster(), new Hunter());
    }

    /** 
     * Constructeur avec un paramètre taille
     * @param size la taille du plateau
     */
    public Game(int size){
        this(size,size,new Monster(), new Hunter());
    }

    /**
     * <p>Permet de récupérer le plateau de jeu</p>
     * @return le plateau de jeu
     */
    public TreeMap<Coordinate, Cell> getGameTreeMap() {
        return this.gameTreeMap;
    }

    /**
     * Permet de récupérer une cellule au coordonnée x et y donnée
     * @param x la coordonnée X
     * @param y la coordonnée Y
     * @return la cellule
     */
    public Cell getCell(int x, int y){
        return this.gameTreeMap.get(new Coordinate(x, y));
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

    public static boolean getExtraMove() {
        return extraMove;
    }

    public static void setExtraMove(boolean extraMove) {
        extraMove = extraMove;
    }

    /**
     * Successeur de isTurnHunter
     * @param isTurnHunter le changement de tour
     */
    public static void setTurnHunter(boolean isTurnHunter) {
        Game.isTurnHunter = isTurnHunter;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }
    public void incrementTurn() {
        setTurn(turn+1);
    }

    /**
     * Permet d'intialiser le plateau
     */
    public void initializeBoard(){
        for(int x=0;x<this.sizeX;x++){
            for(int y=0;y<this.sizeY;y++){
                Coordinate coord = new Coordinate(x, y);
                this.gameTreeMap.put(coord, new Cell('E', new CellEvent(coord, CellInfo.EMPTY)));
            }
        }
        Random r = new Random();
        int xx = r.nextInt(this.sizeX);
        int yy = r.nextInt(this.sizeY);
        int i = 0;
        this.gameTreeMap.get(new Coordinate(xx, yy)).set('X', CellInfo.EXIT);
        xx = r.nextInt(this.sizeX);
        yy = r.nextInt(this.sizeY);
        while(i==0){
            if(this.gameTreeMap.get(new Coordinate(xx, yy)).getInfoCell() != CellInfo.EXIT){
                this.gameTreeMap.get(new Coordinate(xx, yy)).set('M', CellInfo.MONSTER);
                this.monster.addCoordinate(new Coordinate(xx, yy));
                i++;
            }
        }
        i = 0;
        while(i<this.sizeX){
            xx = r.nextInt(this.sizeX);
            yy = r.nextInt(this.sizeY);
            Coordinate c1 = new Coordinate(xx, yy);
            if(this.gameTreeMap.get(c1).getInfoCell() != CellInfo.WALL && this.gameTreeMap.get(c1).getInfoCell() != CellInfo.EXIT && this.gameTreeMap.get(c1).getInfoCell() != CellInfo.MONSTER){
                this.gameTreeMap.get(c1).set('W', CellInfo.WALL);
                i++;
            }
        } 
    }

    /**
     * <p>La méthode qui permet de connaître la coordonée du monstre sur le plateau</p>
     * @return la coordonnée du monstre
     */
    public Coordinate isMonster(){
        int x=0;
        int y=0;
        while(true){
            Coordinate coord = new Coordinate(x, y);
            if(this.gameTreeMap.get(coord).isMonster()){
                return coord;
            }
            y++;
            if(y>3){
                y = 0;
                x++;
            }
        }
    }
    public boolean isWall(int x, int y){
        return this.gameTreeMap.get(new Coordinate(x, y)).isWall();
    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @return la coordonnée du monstre
     */
    public Coordinate getMonsterCoordinate(){
        return this.monster.getCoordinate(this.monster.getMonsterList().size());
        //throw new IllegalArgumentException("Le monstre n'est pas sur le plateau");
    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @param c le CellInfo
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
        throw new IllegalArgumentException("L'information de la case n'est pas sur le plateau");
    }


    /**
     * <p>La méthode qui permet de savoir si le monstre à gagné</p>
     * @return si le monstre à gagné
     */
    public boolean isWinMonster(){
        return (this.getCoordinateCellInfo(CellInfo.MONSTER).equals(CellInfo.EXIT)||winMonster);
    }

    public void setWinMonster(boolean winMonster) {
        this.winMonster = winMonster;
    }

    /**
     * <p>La méthode qui permet de savoir si le chasseur à gagné</p>
     * @return si le chasseur à gagné
     */
    public boolean isWinHunter(){
        return (this.hunter.getCoordinate(this.hunter.size() - 1).equals(this.monster.getCoordinate(this.monster.size() - 1))&& !isTurnHunter);
    }

    /**
     * <p>La méthode qui permet de savoir si la partie est finie</p>
     * @return si la partie est finie
     */
    public boolean isFinish(){
        return this.isWinHunter() || this.isWinMonster();
    }

    /**
     * <p>La méthode qui permet de savoir qui à gagné</p>
     * @return le nom de celui qui à gagné
     */
    public String finishGame(){
        String win = " a gagné !";
        if(isWinMonster()){
            win = this.monster.toString() + win;
        }else if(isWinHunter()){
            win = this.hunter.toString() + win;
        }
        return win;
    }

    /**
     * <p>La méthode qui permet de jouer le monstre</p>
     * @throws MonsterWonException
     */
    public void playMonster() throws MonsterWonException{
        boolean move = false;
        while(!move){
            Coordinate iCoord = this.monster.getMonsterStrategy().play();
            if(this.gameTreeMap.get(iCoord) != null && this.gameTreeMap.get(iCoord).getInfoCell() != CellInfo.WALL){
                if (this.gameTreeMap.get(iCoord).getInfoCell() != CellInfo.EXIT) {
                    throw new MonsterWonException();
                }
                this.gameTreeMap.get(this.isMonster()).set('E', CellInfo.EMPTY);
                this.gameTreeMap.get(iCoord).set('M', CellInfo.MONSTER);
                this.monster.addCoordinate(iCoord);
                move = true;
            }
        }
    }
    /**
     * <p>La méthode qui permet de notifier le déplacement du monstre au chasseur</p>
     */
    public void notifyTurnChange(){
        if (isTurnHunter) {
            isTurnHunter = false;
            incrementTurn();
        }else{
            isTurnHunter = true;
        }
        notifyObservers();
    }

    public void hunterShoot(int row,int col){
        hunter.addCoordinate(new Coordinate(row,col));
    }
    public void monsterMove(int row,int col){
        monster.addCoordinate(new Coordinate(row,col));
    }

    /**
     * <p>La méthode qui permet de jouer</p>
     * Cette méthode permet de jouer en demandant au joueur de saisir le nombre de ligne et de colonne pour initialiser le plateau
     * @throws MonsterWonException
     */
    public void play() throws MonsterWonException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Saisissez le nombre de ligne : ");
        int xP = sc.nextInt();
        sizeX = xP;
        System.out.println("Saisissez le nombre de colonne : ");
        int yP = sc.nextInt();
        sizeY = yP;
        this.initializeBoard();
        for(int x=0;x<xP;x++){
            for(int y = 0; y<yP;y++){
                System.out.println(this.gameTreeMap.get(new Coordinate(x, y)).toString());
            }
        }
        playMonster();
        for(int x=0;x<xP;x++){
            for(int y = 0; y<yP;y++){
                System.out.println(this.gameTreeMap.get(new Coordinate(x, y)).toString());
            }
        }
    }

    /**
     * <p>La méthode qui permet de générer les coordonnées possibles pour le monstre</p>
     * @return la liste des coordonnées possibles pour le monstre
     * @see Coordinate
     */
    public Coordinate[] generatePossibleMove(){
        int monsterRow = this.monster.getMonsterList().get(this.monster.size() - 1).getRow();
        int monsterCol = this.monster.getMonsterList().get(this.monster.size() - 1).getCol();
        Coordinate[] listCoo = {
            new Coordinate(monsterRow - 1, monsterCol), // La coordonnée du gauche
            new Coordinate(monsterRow, monsterCol - 1), // La coordonnée de bas
            new Coordinate(monsterRow, monsterCol + 1), // La coordonnée de haut
            new Coordinate(monsterRow + 1, monsterCol), // La coordonnée du droite
        };
        Coordinate[] listCooMore = {
            new Coordinate(monsterRow - 1, monsterCol), // La coordonnée du gauche
            new Coordinate(monsterRow, monsterCol - 1), // La coordonnée de bas
            new Coordinate(monsterRow, monsterCol + 1), // La coordonnée de haut
            new Coordinate(monsterRow + 1, monsterCol), // La coordonnée du droite
            new Coordinate(monsterRow - 1, monsterCol - 1), // La coordonnée du bas gauche
            new Coordinate(monsterRow - 1, monsterCol + 1), // La coordonnée du haut gauche
            new Coordinate(monsterRow + 1, monsterCol - 1), // La coordonnée du bas droite
            new Coordinate(monsterRow + 1, monsterCol + 1), // La coordonnée du haut droite
        };
        return this.extraMove ? listCooMore : listCoo;
    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée voisine du monstre à l'indice donnée en paramètre</p>
     * @param index l'indice de la coordonnée à récupérer
     * @return la coordonnée à l'indice donnée en paramètre
     * @see Coordinate
     */
    public Coordinate getCoordinateToMove(int index){
        return this.generatePossibleMove()[index];
    }

    /**
     * <p>La méthode qui permet de savoir si le déplacement est valide</p>
     * @param rows la coordonnée de la ligne
     * @param cols la coordonnée de la colonne
     * @return si le déplacement est valide
     */
    private boolean isMoveValid(int rows, int cols){
        Coordinate coo = new Coordinate(rows,cols);
        Coordinate[] listCoo  = this.generatePossibleMove();

        for (int i = 0; i < listCoo.length; i++) {
            if (listCoo[i].equals(coo) && this.gameTreeMap.get(listCoo[i]).getInfoCell() != CellInfo.WALL ) {
                return true;        
            }
        }
        return false;
    }

    /**
     * <p>La méthode qui permet de déplacer le monstre</p>
     * @param toRow la ligne de destination
     * @param toCol la colonne de destination
     * @return si le déplacement à été effectué
     * @see Monster
     * @see Monster#addCoordinate(int, int)
     * @see Monster#getCoordinate(int)
     * @see Monster#getMonsterList()
     * @see Monster#size()
     */
    public boolean moveMonster(int toRow, int toCol) {
        if(!getIsTurnHunter()){
            if(isMoveValid(toRow, toCol)){
                this.monster.addCoordinate(toCol, toRow);
                this.gameTreeMap.replace(this.monster.getCoordinate(this.monster.getMonsterList().size()), new Cell('M', new CellEvent(new Coordinate(toRow,toCol), CellInfo.MONSTER)));
                this.gameTreeMap.replace(this.monster.getCoordinate(this.monster.getMonsterList().size()-1), new Cell('E', new CellEvent(new Coordinate(toRow,toCol), CellInfo.EMPTY)));
                return true;
            }else if (gameTreeMap.get(new Coordinate(toRow,toCol)).getInfoCell()==CellInfo.EXIT){
                System.out.println("Sortie trouvé !");
                return true;
            }else{
                System.out.println("Déplacement impossible !");
            }
        }
        return false;
    }

    /**
     * <p>La méthode qui permet d'obtenir une liste de Coordinate </p>
     * Cette méthode permet de retourner la liste de coordonées des murs présent sur le plateau
     */
    public List<Coordinate> getWallCoordinate(){
        List<Coordinate> tab = new ArrayList<>();
        for(int x = 0; x<this.sizeX; x++){
            for (int y=0; y< this.sizeY; y++){
                if(isWall(x, y)){
                    tab.add(new Coordinate(x, y));
                }
            }
        }
        return tab;
    }

    /**
     * <p>La méthode qui permet d'obtenir une liste de Coordinate </p>
     * Cette méthode permet de retourner la liste de coordonées des cases vides du plateau
     */
    public List<Coordinate> getEmpty(){
        List<Coordinate> tab = new ArrayList<>();
        for(int x = 0; x<this.sizeX; x++){
            for (int y=0; y< this.sizeY; y++){
                if(this.gameTreeMap.get(new Coordinate(x, y)).isEmpty()){
                    tab.add(new Coordinate(x, y));
                }
            }
        }
        return tab;
    }

    /**
     * <p>La méthode qui permet d'obtenir une Coordinate </p>
     * Cette méthode permet de retourner la coordonée de la sortie sur le plateau
     */
    public Coordinate whereExit(){
        return this.getCoordinateCellInfo(CellInfo.EXIT);
    }

    /**
     * <p>Programme principal</p>
     * @param args les arguments
     * @throws MonsterWonException
     */
    public static void main(String[] args) throws MonsterWonException {
        Monster j1 = new Monster("Illies");
        Hunter j2 = new Hunter("Hocine");
        Game g1 = new Game(j1, j2);
        g1.play();
    }
}
