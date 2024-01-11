package main.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;

import main.java.actors.Hunter;
import main.java.actors.Monster;
import main.java.exception.InvalidCoordinateException;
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
    /**
     * Permet de savoir si le monstre a gagner 
     */
    private boolean winMonster = false;
    /**
     * Permet de savoir si le chasseur a gagner 
     */
    private boolean winHunter = false;
    /**
     * Permet de savoir si les déplacement sont possible en diagonal 
     */
    protected static boolean extraMove = false;
    /**
     * Permet de savoir si la partie est terminer 
     */
    private boolean gameOver = false;
    /**
     * Permet de savoir si l'ia du monstre doit etre utilisé 
     */
    private boolean isMonsterAI = false;
    /**
     * Permet de savoir si l'ia du chasseur doit etre utilisé 
     */
    private boolean isHunterAI = false;
    /**
     * Permet de savoir la probilité des murs 
     */
    private static int probaWall = 0;
    /**
     * Permet de savoir le brouillard 
     */
    private int fog = 0;
    private boolean predefined = false;

    private Board board;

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
     * Constructeur de la Classe Game
     * @param board le plateau
     * @param monster le monstre
     * @param hunter le chasseur
     * @throws InvalidCoordinateException si la coordonnée est invalide
     */
    public Game(Board board, Monster monster, Hunter hunter) throws InvalidCoordinateException {
        this.sizeX = board.getheight();
        this.sizeY = board.getwidth();
        this.gameTreeMap = board.getBoard();
        this.board = board;
        this.monster = monster;
        this.hunter = hunter;
        this.monster.addCoordinate(board.getFirstOccurence(CellInfo.MONSTER));
        turn = 1;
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
        board = new Board();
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
     * <p>Permet de modifier le plateau de jeu</p>
     * @param gameTreeMap le plateau de jeu à modifier
     */
    public void setGameTreeMap(TreeMap<Coordinate, Cell> gameTreeMap){
        this.gameTreeMap = gameTreeMap;
    }
    /**
     * A FIXER PROBLEME VISUEL
     * Permet de récupérer une cellule au coordonnée x et y donnée
     * @param row la coordonnée X
     * @param col la coordonnée Y
     * @return la cellule
     */
    public Cell getCell(int row, int col){
        //System.out.println(this.gameTreeMap.get(new Coordinate(row, col)));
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
    public boolean getIsTurnHunter() {
        return isTurnHunter;
    }

    /**
     * Permet de récupérer si les mouvement en diagonal sont autirisé
     * @return si les mouvement en diagonal sont autirisé
     */
    public static boolean getExtraMove() {
        return Game.extraMove;
    }

    /**
     * Permet paramètrer si les mouvement en diagonal sont autirisé
     * @param active si les mouvement en diagonal sont autorisés
    */
    public static void setExtraMove(boolean active) {
        Game.extraMove = active;
    }
    /**
     * Permet de récupérer si la partie est terminer
     * @return si la partie est terminer
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Permet d'indiquer que la partie est terminer
     * @param gameOver si la partie est terminer ou non
     */
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    /**
     * Successeur de isTurnHunter
     * @param isTurnHunter le changement de tour
     */
    public void setIsTurnHunter(boolean isTurnHunter) {
        this.isTurnHunter = isTurnHunter;
    }

    /**
     * Permet de connaitre le tour de la partie
     * @return le tour de la partie
     */
    public int getTurn() {
        return this.turn;
    }
    /**
     * Permet de paramètrer le tour de la partie
     * @param turn le tour de la partie à modifier
     */
    public void setTurn(int turn) {
        this.turn = turn;
    }

    /**
     * Incrémente le tour de la partie de 1
     */
    public void incrementTurn() {
        setTurn(turn+1);
    }

    /**
     * Permet de savoir si c'est le tour du monstre
     * @return si c'est le tour du monstre
     */
    public static boolean isIsTurnHunter() {
        return isTurnHunter;
    }
    /**
     * Permet de savoir si le monstre est une IA
     * @return si le monstre est une IA
     */
    public boolean isMonsterAI() {
        return this.isMonsterAI;
    }
    /**
     * Permet de savoir si le chasseur est une IA
     * @return si le chasseur est une IA
     */
    public boolean isHunterAI() {
        return this.isHunterAI;
    }

    /**
     * Permet de modifier si le monstre est une ia
     * @param isMonsterAI si le monstre est une ia
     */
    public void setMonsterAI(boolean isMonsterAI) {
        this.isMonsterAI = isMonsterAI;
    }
    /**
     * Permet d'indiquer que le chasseur est oui ou non une ia
     * @param isHunterAI si le chasseur est une ia
     */
    public void setHunterAI(boolean isHunterAI) {
        this.isHunterAI = isHunterAI;
    }

    /**
     * Permet de connaitre la distance du brouillard
     * @return la distance du brouillard
     */
    public int getFog() {
        return this.fog;
    }

    /**
     * Permet d'indiquer la distance du brouillard
     * @param fog la distance du brouillard à modifier
     */
    public void setFog(int fog) {
        this.fog = fog;
    }

    /**
     * Permet de connaitre si le plateau est prédéfini
     * @return si le plateau est prédéfini
     */
    public boolean isPredefined() {
        return predefined;
    }

    /**
     * Permet d'indiquer si le plateau est prédéfini
     * @param predefined si le plateau est prédéfini ou non
     */
    public void setPredefined(boolean predefined) {
        this.predefined = predefined;
    }

    /**
     * Permet de récupérer le plateau
     * @return le plateau
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Permet de modifier le plateau
     * @param board le plateau à modifier
     */
    public void setBoard(Board board) {
        this.board = board;
    }

    /**
     * <p>La méthode qui permet d'initialiser le plateau</p>
     */
    public void initializeBoard(){
        Random r = new Random();
        Coordinate cooMonster = new Coordinate(r.nextInt(this.getSizeX()),r.nextInt(getSizeY()));
        Coordinate cooExit = new Coordinate(r.nextInt(this.getSizeX()),r.nextInt(getSizeY()));

        board = new Board(sizeX, sizeY, cooMonster.getRow(), cooMonster.getCol(),cooExit.getRow(),cooExit.getCol(),this.probaWall);

        this.monster.addCoordinate(cooMonster);
        this.gameTreeMap =  board.getBoard();
    }

    /**
     * <p>La méthode qui permet de modifier la probabilité d'avoir un mur</p>
     * @param proba la nouvelle probabilité de générer un mur
     */
    public static void setProba(int proba){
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
     * <p>La méthode qui permet d'ajouter une coordonée a l'historique du monstre</p>
     * @param monsterCoo la coordonnée du monstre à ajouter
     */
    public void addMonsterCoordinate(Coordinate monsterCoo){
        monster.addCoordinate(monsterCoo);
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

    /**
     * La methode qui permet d'indiquer que le monstre à gagné
     * @param winMonster si le monstre à gagné
     */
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
     */
    public void playMonster(){
        this.monster.monsterStrategy = new MonsterStrategy(this.getBooleanMap(),this);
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

    /**
     * Permet de recommencer une nouvelle partie 
     */
    public void resetGame(){
        getHunter().resetHunter();
        if (!isPredefined() || monster.size()>1){
            initializeBoard();
        }
        gameTreeMap = board.getBoard();
        if (monster.size()>1) {
            getMonster().resetMonster();
            getMonster().addCoordinate(board.getMonsterCoordinate());
        }
        setGameOver(false);
        setTurn(1);
        setWinMonster(false);
        setIsTurnHunter(false);
    }

    /**
     * Permet au chasseur de tirer 
     * @param row coordonné en X
     * @param col coordonné en Y
     */
    public void hunterShoot(int row,int col){
        hunter.addCoordinate(new Coordinate(row,col));
    }

    /**
     * Permet au Monstre de bouger 
     * @param row coordonné en X
     * @param col coordonné en Y
     */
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
     * @return la liste de coordonées des murs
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
     * @return la liste de coordonées des cases vides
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
     * @return la coordonée de la sortie
     */
    public Coordinate whereExit(){
        return this.getCoordinateCellInfo(CellInfo.EXIT);
    }

    /**
     * <p>La méthode qui permet d'obtenir un tableau à double dimension de boolean représentant la map </p>
     * Cette méthode permet de retourner un tableau à double dimension de boolean représentant la map
     * @return un tableau à double dimension de boolean représentant la map
     */
    public boolean[][] getBooleanMap(){
        boolean[][] map = new boolean[getSizeX()][getSizeY()];
        TreeMap<Coordinate, Cell> tmp = getGameTreeMap();
        for(int x = 0; x < getSizeX(); x ++){
            for(int y = 0; y < getSizeY(); y ++){
                if(tmp.get(new Coordinate(x,y)).getInfoCell().equals(CellInfo.WALL)){
                    map[x][y] = false;
                }else{
                    map[x][y] = true;
                }
            }
        }
        return map;
    }
}
