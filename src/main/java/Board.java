package main.java;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.exception.InvalidCoordinateException;

public class Board {

    private int width;
    private int height;
    private TreeMap<Coordinate, Cell> grid = new TreeMap<>();
    private final int[] DX = {0, 1, 0, -1};
    private final int[] DY = {-1, 0, 1, 0};
    private static Random r = new Random();
    private Coordinate monster;
    private Coordinate exit;

    /**
     * COnstructeur de Board
     * @param width
     * @param height
     * @param xMonster
     * @param yMonster
     * @param xExit
     * @param yExit
     * @param propa
     */
    public Board(int width, int height, int xMonster, int yMonster, int xExit, int yExit, int propa) {
        this.width = width;
        this.height = height;

        monster = new Coordinate(xMonster, yMonster);
        exit = new Coordinate(xExit, yMonster);

        initgrid(propa);
        generateBoard(xMonster, yMonster, xExit, yExit);
        setMonsterExit(xMonster, yMonster, xExit, yExit);
        cleanNextToExit(xExit,xMonster);

    }
 
    /**
     * COnstructeur de Board
     * @param width
     * @param height
     * @param propa
     */
    public Board(int width, int height, int propa) {
        this(width, height, r.nextInt(width), r.nextInt(height), r.nextInt(width), r.nextInt(height), propa);
        displayBoard();
    }
    public Board() {
        this(10, 10, r.nextInt(10), r.nextInt(10), r.nextInt(10), r.nextInt(10), 25);
        displayBoard();
    }
    /**
     * COnstructeur de Board
     * @param width
     * @param height
     * @param map
     */
    public Board(int width, int height, TreeMap<Coordinate,Cell> map) {
        this.width  =width;
        this.height = height;
        this.grid = map;
    }

    /**
     * Construit un Board a partir d'un fichier txt
     * @param file
     * @throws InvalidCoordinateException
     */
    public Board(String file) throws InvalidCoordinateException{
        this.convertFileToTreeMap(file);
    }

    public Coordinate getMonster() {
        return monster;
    }

    public void setMonster(Coordinate monster) {
        this.monster = monster;
    }

    private void cleanNextToExit(int xExit, int yExit) {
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
        Random rand = new Random();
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
     * @param xMonster
     * @param yMonster
     * @param xExit
     * @param yExit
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
         * @param x
         * @param y
         * @return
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
     * @param x
     * @param y
     * @param xExit
     * @param yExit
     * @return
     */
    private boolean isValide(int x, int y, int xExit, int yExit) {
        return x > 0 && x < width - 1 && y > 0 && y < height - 1 &&
               (x != xExit || y != yExit) && this.isValide(x,y) && this.grid.get(new Coordinate(x,y)).getInfoCell() == CellInfo.WALL;
    }

    /**
     * Positionne le monstre et la sortie
     * @param xMonster
     * @param yMonster
     * @param xExit
     * @param yExit
     */
    public void setMonsterExit(int xMonster, int yMonster, int xExit, int yExit){
        this.grid.put(new Coordinate(xMonster,yMonster),new Cell('M', new CellEvent(new Coordinate(xMonster,yMonster), CellInfo.MONSTER)));
        this.grid.put(new Coordinate(xExit,yExit),new Cell('X', new CellEvent(new Coordinate(xExit,yExit), CellInfo.EXIT)));
    }
            
        
    /**
     * retourne le plateau
     * @return
     */
    public TreeMap<Coordinate, Cell> getBoard(){
        return this.grid;
    }

    /**
     * retourne le premiere Cellinfo dans le plateau de jeu
     * @param ci la valeur recherché
     * @return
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
     * @return
     */
    public int getwidth() {
        return width;
    }
    /**
     * Permet obtenir la hauteur
     * @return
     */
    public int getheight() {
        return height;
    }
    
    /**
     * Permet d'obtenir le plateau de jeu
     * @return
     */
    public TreeMap<Coordinate, Cell> getgrid() {
        return grid;
    }
    /**
     * Permet d'obtenir la coordonnée du monstre
     * @return
     */
    public Coordinate getMonsterCoordinate(){
        return this.monster;
    }

    /**
     * Permet d'obtenir la coordonnée de la sortie
     * @return
     */
    public Coordinate getExitCoordinate(){
        return this.exit;
    }

    /**
     * Permet d'obtenir une liste avec toutes les coordonnée des murs
     * @return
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
     * @return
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
         * @param filePath
         * @throws InvalidCoordinateException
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
     * @param car
     * @param coo
     * @return
     */
    public Cell convertCarToCell(char car, Coordinate coo){
        if (car == '#' || car == 'W') {
            return new Cell('W', new CellEvent(coo, CellInfo.WALL));
        }
        if (car == 'M' || car == 'm') {
            this.monster = coo;
            return new Cell('M', new CellEvent(coo, CellInfo.MONSTER));

        }
        if (car == 'X' || car == 'x') {
            return new Cell('X', new CellEvent(coo, CellInfo.EXIT));
        }
        else{
            return new  Cell('E', new CellEvent(coo, CellInfo.EMPTY));
        }
    }


    public static void main(String[] args) throws InvalidCoordinateException {

        Board board = new Board("src/main/resources/mapTexte.txt");

        board.displayBoard();
    }
}