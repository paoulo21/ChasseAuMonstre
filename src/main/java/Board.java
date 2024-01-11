package main.java;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.exception.InvalidCoordinateException;

/**
 * <p>La classe qui initialise le plateau de jeu</p>
 * La classe Board permet de créer un plateau de jeu.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Board {

    private int width;
    private int height;
    private TreeMap<Coordinate, Cell> grid = new TreeMap<>();
    private static final int[] DX = {0, 1, 0, -1};
    private static final int[] DY = {-1, 0, 1, 0};
    private static Random r = new Random();
    private Coordinate monster;
    private Coordinate exit;
    private Random rand = new Random();
    /**
     * Constructeur de Board
     * @param width la largeur du plateau
     * @param height la hauteur du plateau
     * @param xMonster la coordonnée x du monstre
     * @param yMonster la coordonnée y du monstre
     * @param xExit la coordonnée x de la sortie
     * @param yExit la coordonnée y de la sortie
     * @param propa la probabilité qu'il y ait un mur sur une case
     */
    public Board(int width, int height, int xMonster, int yMonster, int xExit, int yExit, int propa) {
        this.width = width;
        this.height = height;

        monster = new Coordinate(xMonster, yMonster);
        exit = new Coordinate(xExit, yMonster);

        initgrid(propa);
        generateBoard(xMonster, yMonster, xExit, yExit);
        setMonsterExit(xMonster, yMonster, xExit, yExit);
        cleanNextToExit();
    }

    /**
     * Le constructeur de Board
     * @param width la largeur du plateau
     * @param height la hauteur du plateau
     * @param propa la probabilité qu'il y ait un mur sur une case
     */
    public Board(int width, int height, int propa) {
        this(width, height, r.nextInt(width), r.nextInt(height), r.nextInt(width), r.nextInt(height), propa);
        displayBoard();
    }

    /**
     * Le constructeur par défaut de Board
     */
    public Board() {
        this(10, 10, r.nextInt(10), r.nextInt(10), r.nextInt(10), r.nextInt(10), 25);
        displayBoard();
    }
    /**
     * Le constructeur de Board
     * @param width la largeur du plateau
     * @param height la hauteur du plateau
     * @param map le plateau
     */
    public Board(int width, int height, TreeMap<Coordinate,Cell> map) {
        this.width  =width;
        this.height = height;
        this.grid = map;
    }

    /**
     * Construit un Board a partir d'un fichier txt
     * @param file le fichier txt
     * @throws InvalidCoordinateException si le fichier txt n'est pas valide
     */
    public Board(String file) throws InvalidCoordinateException{
        this.convertFileToTreeMap(file);
    }

    /**
     * @return la coordonnée du monstre
     */
    public Coordinate getMonster() {
        return monster;
    }

    /**
     * Permet de modifier la coordonnée du monstre
     * @param monster la nouvelle coordonnée du monstre
     */
    public void setMonster(Coordinate monster) {
        this.monster = monster;
    }

    private void cleanNextToExit() {
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if ((i != 0 && j != 0) && grid.get(new Coordinate(i, j)) != null && grid.get(new Coordinate(i, j)).getInfoCell() == CellInfo.WALL) {
                    grid.get(new Coordinate(i, j)).set('E', CellInfo.EMPTY);
                }
            }
        }
    }

    /**
     * Initialise le palteau de jeu
     * @param propa la probabité qu'il y ait un mur sur une case
     */
    private void initgrid(int propa) {

        int valueAlea;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                valueAlea = rand.nextInt(100);
                if (valueAlea > propa) {
                    this.grid.put(new Coordinate(i,j), new Cell('E', new CellEvent(new Coordinate(i,j), CellInfo.EMPTY)));
                }else{
                    this.grid.put(new Coordinate(i,j), new Cell('W', new CellEvent(new Coordinate(i,j), CellInfo.WALL)));
                }
            }
        }
    }
    
    /**
     * Permet d'affciher la plateau de jeu dans le terminal
     */
    public void displayBoard() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                try {
                    System.out.print(this.grid.get(new Coordinate(i,j)).getName());
                } catch (Exception e) {
                    System.out.println("NULL");
                }
                
            }
            System.out.println();
        }
    }

    
    /**
     * Creer le plateau de jeu  
     * @param xMonster la coordonnée x du monstre
     * @param yMonster la coordonnée y du monstre
     * @param xExit la coordonnée x de la sortie
     * @param yExit la coordonnée y de la sortie
     */
    private void generateBoard(int xMonster, int yMonster, int xExit, int yExit) {
        int[] directions = {0, 1, 2, 3};
            for (int direction : directions) {
                int nx = xMonster + DX[direction] * 2;
                int ny = yMonster + DY[direction] * 2;
        
            if (isValide(nx, ny, xExit, yExit) && !isDeadEnd(nx, ny)) {
                this.grid.put(new Coordinate(xMonster + DX[direction], yMonster + DY[direction]), new Cell('E', new CellEvent(new Coordinate(xMonster + DX[direction], yMonster + DY[direction]), CellInfo.EMPTY)));
                this.grid.put(new Coordinate(nx, ny), new Cell('E', new CellEvent(new Coordinate(nx, ny), CellInfo.EMPTY)));
                generateBoard(nx, ny, xExit, yExit);
            }
        }
    }
        /**
         * Permet de savoir si les valeurs sont valide
         * @param x la coordonnée x
         * @param y la coordonnée y
         * @return true si les valeurs sont valide
         */
    public boolean isValide(int x, int y){
        return (x >= 0 && y >= 0) && (x < height && y < width);
    }

    private boolean isDeadEnd(int x, int y) {
        int[] directions = {0, 1, 2, 3};
        int count = 0;
    
        for (int i = 0; i < directions.length; i++) {
            int nx = x + DX[directions[i]];
            int ny = y + DY[directions[i]];
    
            if (isValide(nx, ny)) {
                count++;
            }
        }
    
        return count <= 1;
    }



    /**
     * permet de voir si une coordonnée est valide
     * @param x la coordonnée x
     * @param y la coordonnée y
     * @param xExit la coordonnée x de la sortie
     * @param yExit la coordonnée y de la sortie
     * @return true si la coordonnée est valide
     */
    private boolean isValide(int x, int y, int xExit, int yExit) {
        return x > 0 && x < width - 1 && y > 0 && y < height - 1 && (x != xExit || y != yExit) && this.isValide(x,y) && this.grid.get(new Coordinate(x,y)).getInfoCell() == CellInfo.WALL;
    }

    /**
     * Positionne le monstre et la sortie
     * @param xMonster la coordonnée x du monstre
     * @param yMonster la coordonnée y du monstre
     * @param xExit la coordonnée x de la sortie
     * @param yExit la coordonnée y de la sortie
     */
    public void setMonsterExit(int xMonster, int yMonster, int xExit, int yExit){
        this.grid.put(new Coordinate(xMonster,yMonster),new Cell('M', new CellEvent(new Coordinate(xMonster,yMonster), CellInfo.MONSTER)));
        this.grid.put(new Coordinate(xExit,yExit),new Cell('X', new CellEvent(new Coordinate(xExit,yExit), CellInfo.EXIT)));
    }
            
        
    /**
     * retourne le plateau
     * @return le plateau
     */
    public TreeMap<Coordinate, Cell> getBoard(){
        return this.grid;
    }

    /**
     * retourne le premiere Cellinfo dans le plateau de jeu
     * @param ci la valeur recherché
     * @return la coordonnée de la valeur recherché
     * @throws InvalidCoordinateException si aucune valeur n'est trouvé 
     */
    public Coordinate getFirstOccurence(CellInfo ci) throws InvalidCoordinateException{
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Coordinate coo = new Coordinate(i,j);
                if(this.getBoard().get(coo).getInfoCell() == ci) return coo;
            }
        }
        throw new InvalidCoordinateException("Le monstre n'est pas sur le plateau");
    }
    
    /**
     * Permet obtenir la largerur
     * @return la largeur
     */
    public int getwidth() {
        return this.width;
    }
    /**
     * Permet obtenir la hauteur
     * @return la hauteur
     */
    public int getheight() {
        return this.height;
    }
    
    /**
     * Permet d'obtenir le plateau de jeu
     * @return le plateau de jeu
     */
    public TreeMap<Coordinate, Cell> getgrid() {
        return this.grid;
    }
    /**
     * Permet d'obtenir la coordonnée du monstre
     * @return la coordonnée du monstre
     */
    public Coordinate getMonsterCoordinate(){
        return this.monster;
    }

    /**
     * Permet d'obtenir la coordonnée de la sortie
     * @return la coordonnée de la sortie
     */
    public Coordinate getExitCoordinate(){
        return this.exit;
    }

    /**
     * Permet d'obtenir une liste avec toutes les coordonnée des murs
     * @return la liste des coordonnée des murs
     */
    private List<Coordinate> getWalls(){
        List<Coordinate> list = new ArrayList<>();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (grid.get(new Coordinate(i,j)).getInfoCell() == CellInfo.WALL) {
                    list.add(new Coordinate(i,j));                    
                }
            }
        }
        return list;
    }

        /**
     * Permet d'obtenir une liste avec toutes les coordonnée des case vide
     * @return la liste des coordonnée des case vide
     */
    private List<Coordinate> getEmptys(){
        List<Coordinate> list = new ArrayList<>();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (grid.get(new Coordinate(i,j)).getInfoCell() == CellInfo.EMPTY) {
                    list.add(new Coordinate(i,j));                    
                }
            }
        }
        return list;
    }



        /**
         * Converti un fichier txt en un plateau de jeu
         * @param filePath le chemin du fichier txt
         * @throws InvalidCoordinateException si les coordonnées ne sont pas valide
         */
    public void convertFileToTreeMap(String filePath) throws InvalidCoordinateException {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            TreeMap<Coordinate,Cell> map = new TreeMap<>();
            String line;
            int row = 0;

            int sizeX = 0 ;
            int sizeY = 0;

            while ((line = reader.readLine()) != null) {
                char[] charArray = line.toCharArray();
                sizeY = charArray.length;
                for (int i = 0; i < charArray.length; i++) { 
                    map.put(new Coordinate(row,i) , convertCarToCell(charArray[i], new Coordinate(row,i)));
                }
                row++;
            }
            sizeX = row;

            reader.close();
            this.grid = map;
            this.height = sizeX;
            this.width = sizeY;

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Permet de savoir si le plateau est valide
     * @param map le plateau
     * @param sizeX la largeur
     * @param sizeY la hauteur
     * @return true si le plateau est valide
     */
    public static boolean isValidBoard(TreeMap<Coordinate,Cell> map,int sizeX, int sizeY){
        boolean monster = false;
        boolean exit = false;

        for (int i = 0; i < sizeX; i++) {
            for (int j = 0; j < sizeY; j++) {
                if (map.get(new Coordinate(i,j)).getInfoCell() == CellInfo.MONSTER) {
                    monster = true;
                }
                if (map.get(new Coordinate(i,j)).getInfoCell() == CellInfo.EXIT) {
                    exit = true;
                }
            }
        }
        return monster && exit;
    }

    /**
     * Convertie un caractere en un Cell
     * @param car le caractere
     * @param coo la coordonnée
     * @return la cellule
     */
    public Cell convertCarToCell(char car, Coordinate coo){
        if (car == '#' || car == 'W') {
            return new Cell('W', new CellEvent(coo, CellInfo.WALL));
        } else if (car == 'M' || car == 'm') {
            this.monster = coo;
            return new Cell('M', new CellEvent(coo, CellInfo.MONSTER));
        } else if (car == 'X' || car == 'x') {
            return new Cell('X', new CellEvent(coo, CellInfo.EXIT));
        } else{
            return new  Cell('E', new CellEvent(coo, CellInfo.EMPTY));
        }
    }

    /**
     * Programme principal
     * @param args les arguments
     * @throws InvalidCoordinateException si les coordonnées ne sont pas valide
     */
    public static void main(String[] args) throws InvalidCoordinateException {
        Board board = new Board("src/main/resources/mapTexte.txt");
        board.displayBoard();
    }
}