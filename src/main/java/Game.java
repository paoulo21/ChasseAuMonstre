package main.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;

import main.java.actors.Hunter;
import main.java.actors.Monster;
import main.java.exception.MonsterWonException;
import main.java.strategy.MonsterStrategy;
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
     * La taille par défaut du plateau
     */
    private static final int DEF_SIZE= 10;
    /**
     * La tailleX MINIMUM du plateau
     */
    private static final int MIN_SIZE = 5;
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
    private boolean winHunter = false;
    protected static boolean extraMove = false;
    private boolean gameOver = false;
    private boolean isMonsterAI = false;
    private boolean isHunterAI = false;
    private static int probaWall = 0;
    private int fog = 0;

    /**
     * Constructeur avec des paramètres
     * @param row la taille X du plateau
     * @param col la taille Y du plateau
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(int row, int col, Monster monster, Hunter hunter) {
        if(row < MIN_SIZE){
            this.sizeX = MIN_SIZE;
        }else{
            this.sizeX = row;
        }
        if(row < MIN_SIZE){
            this.sizeY = MIN_SIZE;
        }else{
            this.sizeY = col;
        }
        this.monster = monster;
        this.hunter = hunter;
        turn = 1;
        initializeBoard();
    }

    /**
     * Constructeur avec des paramètres
     * @param monster le monstre
     * @param hunter le chasseur
     */
    public Game(Monster monster, Hunter hunter) {
        this(DEF_SIZE,DEF_SIZE,monster,hunter);
    }

    /**
     * Constructeur par défaut
     */
    public Game() {
        this(DEF_SIZE,DEF_SIZE,new Monster(), new Hunter());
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
     * A FIXER PROBLEME VISUEL
     * Permet de récupérer une cellule au coordonnée x et y donnée
     * @param row la coordonnée X
     * @param col la coordonnée Y
     * @return la cellule
     */
    public Cell getCell(int row, int col){
        System.out.println(this.gameTreeMap.get(new Coordinate(row, col)));
        if(this.gameTreeMap.get(new Coordinate(row, col)) == null){
            this.gameTreeMap.put(new Coordinate(row, col), new Cell('E', new CellEvent(new Coordinate(row, col), CellInfo.EMPTY)));
        }
        return this.gameTreeMap.get(new Coordinate(row, col));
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

    public static void setExtraMove(boolean active) {
        extraMove = active;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    /**
     * Successeur de isTurnHunter
     * @param isTurnHunter le changement de tour
     */
    public static void setIsTurnHunter(boolean isTurnHunter) {
        Game.isTurnHunter = isTurnHunter;
    }

    public int getTurn() {
        return this.turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }
    public void incrementTurn() {
        setTurn(turn+1);
    }

    public static boolean isIsTurnHunter() {
        return isTurnHunter;
    }

    public boolean isMonsterAI() {
        return isMonsterAI;
    }

    public boolean isHunterAI() {
        return isHunterAI;
    }


    public void setMonsterAI(boolean isMonsterAI) {
        this.isMonsterAI = isMonsterAI;
    }

    public void setHunterAI(boolean isHunterAI) {
        this.isHunterAI = isHunterAI;
    }

    public int getFog() {
        return fog;
    }

    public void setFog(int fog) {
        this.fog = fog;
    }

    /**
     * <p>La méthode qui permet d'initialiser le plateau</p>
     */
    public void initializeBoard(){
        /*Coordinate monster = new Coordinate(0, 0);
        Coordinate exit;

        for(int row=0;row<this.sizeX;row++){
            for(int col=0;col<this.sizeY;col++){
                Coordinate coord = new Coordinate(row, col);
                this.gameTreeMap.put(coord, new Cell('E', new CellEvent(coord, CellInfo.EMPTY)));
            }
        }
        Random r = new Random();
        int xx = r.nextInt(this.sizeX);
        int yy = r.nextInt(this.sizeY);
        int cpt = 0;
        this.gameTreeMap.get(new Coordinate(xx, yy)).set('X', CellInfo.EXIT);
        xx = r.nextInt(this.sizeX);
        yy = r.nextInt(this.sizeY);
        while(cpt==0){
            if(this.gameTreeMap.get(new Coordinate(xx, yy)).getInfoCell() != CellInfo.EXIT){
                this.gameTreeMap.get(new Coordinate(xx, yy)).set('M', CellInfo.MONSTER);
                this.monster.addCoordinate(new Coordinate(xx, yy));
                ++cpt;
            }
        }
        cpt = 0;

        while(cpt<this.sizeX){
            xx = r.nextInt(this.sizeX);
            yy = r.nextInt(this.sizeY);
            Coordinate c1 = new Coordinate(xx, yy);
            if(this.gameTreeMap.get(c1).getInfoCell() != CellInfo.WALL && this.gameTreeMap.get(c1).getInfoCell() != CellInfo.EXIT && this.gameTreeMap.get(c1).getInfoCell() != CellInfo.MONSTER){
                this.gameTreeMap.get(c1).set('W', CellInfo.WALL);
                cpt++;
            }
        } */

        Random r = new Random();
        Coordinate cooMonster = new Coordinate(r.nextInt(this.getSizeX()),r.nextInt(getSizeY()));
        Coordinate cooExit = new Coordinate(r.nextInt(this.getSizeX()),r.nextInt(getSizeY()));

        Board board = new Board(sizeX, sizeY, cooMonster.getRow(), cooMonster.getCol(),cooExit.getRow(),cooExit.getCol(),this.probaWall);

        this.monster.addCoordinate(cooMonster);
        this.gameTreeMap =  board.getBoard();
    }

    public static  void setProba(int proba){
        probaWall = proba;
    }

    /**
     * <p>La méthode qui permet de connaître la coordonée du monstre sur le plateau</p>
     * @return la coordonnée du monstre
     */
    public Coordinate isMonster(){
        int row=0;
        int col=0;
        while(true){
            Coordinate coord = new Coordinate(row, col);
            if(this.gameTreeMap.get(coord).isMonster()){
                return coord;
            }
            col++;
            if(col>3){
                col = 0;
                row++;
            }
        }
    }

    /**
     * <p>La méthode qui permet de savoir si la case est un mur</p>
     * @param row la coordonnée X
     * @param col la coordonnée Y
     * @return si la case est un mur
     */
    public boolean isWall(int row, int col){
        return this.gameTreeMap.get(new Coordinate(row, col)).isWall();
    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @return la coordonnée du monstre
     * @see Monster
     * @see Monster#getCoordinate(int)
     * @see Monster#size()
     * @throws IllegalArgumentException si le monstre n'est pas sur le plateau
     */
    public Coordinate getMonsterCoordinate(){
        try {
            return this.monster.getCoordinate(this.monster.size());
        } catch (Exception e) {
            throw new IllegalArgumentException("Le monstre n'est pas sur le plateau");
        }

    }

    /**
     * <p>La méthode qui permet de récupérer la coordonnée du monstre</p>
     * @param info le CellInfo
     * @return la coordonnée du CellInfo
     */
    public Coordinate getCoordinateCellInfo(CellInfo info){
        for (int row = 0; row < this.sizeX; row++) {
            for (int col = 0; col < this.sizeY; col++) {
                if (this.getCell(row, col).getInfoCell() == info) {
                    return new Coordinate(row,col);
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
        return this.winMonster;
    }

    public void setWinMonster(boolean winMonster) {
        this.winMonster = winMonster;
    }

    /**
     * <p>La méthode qui permet de savoir si le chasseur à gagné</p>
     * @return si le chasseur à gagné
     */
    public boolean isWinHunter(){
        if (hunter.size()>0) {
            return (this.hunter.getCoordinate(this.hunter.size() - 1).equals(this.monster.getCoordinate(this.monster.size())) && !isTurnHunter);
        }else {
            return false;
        }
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
    public void playMonster(){
        this.monster.monsterStrategy = new MonsterStrategy(this);
        boolean move = false;
        while(!move){
            Coordinate iCoord = this.monster.getMonsterStrategy().play();
            /*this.gameTreeMap.get(this.isMonster()).set('E', CellInfo.EMPTY);
            this.gameTreeMap.get(iCoord).set('M', CellInfo.MONSTER);*/
            this.monster.addCoordinate(iCoord);
            move = true; 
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

    public void resetGame(){
        getMonster().resetMonster();
        getHunter().resetHunter();
        initializeBoard();
        setGameOver(false);
        setTurn(1);
        setWinMonster(false);
        Game.setIsTurnHunter(false);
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
     */
    public void play(){
        initializeBoard();
        System.out.println("Exit : " + this.whereExit());
        System.out.println("Monster : " + this.getMonsterCoordinate());
        List<Coordinate> wall = this.getWallCoordinate();
        for(int i=0;i<wall.size();i++){
            System.out.println(wall.get(i));
        }
        /*for(int row=0;row<sizeX;row++){
            for(int col = 0; col<sizeY;col++){
                System.out.println(this.gameTreeMap.get(new Coordinate(row, col)).toString());
            }
        }
        System.out.println("ICI");*/
        playMonster();
        /*for(int row=0;row<sizeX;row++){
            for(int col = 0; col<sizeY;col++){
                System.out.println(this.gameTreeMap.get(new Coordinate(row, col)).toString());
            }
        }*/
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
        if (extraMove) {
            Coordinate[] listCooMore = {
            new Coordinate(monsterRow - 1, monsterCol - 1), // La coordonnée du bas gauche
            new Coordinate(monsterRow - 1, monsterCol + 1), // La coordonnée du haut gauche
            new Coordinate(monsterRow + 1, monsterCol - 1), // La coordonnée du bas droite
            new Coordinate(monsterRow + 1, monsterCol + 1), // La coordonnée du haut droite
            };
            Coordinate[] allMove = new Coordinate[listCoo.length + listCooMore.length];
            System.arraycopy(listCoo, 0, allMove, 0, listCoo.length);
            System.arraycopy(listCooMore, 0, allMove, listCoo.length, listCooMore.length);
            System.out.println(Arrays.toString(allMove));
            return allMove;
            
        }
        return listCoo;
        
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

        for (int cpt = 0; cpt < listCoo.length; cpt++) {
            if (listCoo[cpt].equals(coo) && this.gameTreeMap.get(listCoo[cpt]).getInfoCell() == CellInfo.EMPTY ) {
                return true;        
            }
            else if(listCoo[cpt].equals(coo) && this.gameTreeMap.get(listCoo[cpt]).getInfoCell() == CellInfo.EXIT){
                this.setWinMonster(true);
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
            }/*else if (gameTreeMap.get(new Coordinate(toRow,toCol)).getInfoCell()==CellInfo.EXIT){
                System.out.println("Sortie trouvé !");
                return true;
            }*/else if (gameTreeMap.get(new Coordinate(toRow,toCol)).getInfoCell()==CellInfo.MONSTER){
                System.out.println("C'est " + this.monster.toString() + " !");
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
        for(int row = 0; row<this.sizeX; row++){
            for (int col=0; col< this.sizeY; col++){
                if(this.gameTreeMap.get(new Coordinate(row, col)) !=null && isWall(row, col)){
                    tab.add(new Coordinate(row, col));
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
        for(int row = 0; row<this.sizeX; row++){
            for (int col=0; col< this.sizeY; col++){
                if(this.gameTreeMap.get(new Coordinate(row, col)) != null && this.gameTreeMap.get(new Coordinate(row, col)).isEmpty()){
                    tab.add(new Coordinate(row, col));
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
    public static void main(String[] args) {
        Monster j1 = new Monster("Illies");
        Hunter j2 = new Hunter("Hocine");
        Game g1 = new Game(j1, j2);
        g1.initializeBoard();
        g1.monster.monsterStrategy = new MonsterStrategy(g1);
        System.out.println(g1.getMonster().getMonsterStrategy().getParcours()); 
    }
}
