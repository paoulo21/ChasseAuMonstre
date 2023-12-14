package main.java;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

public class Board {

    private final int WIDTH;
    private final int HEIGHT;
    private final TreeMap<Coordinate, Cell> GRID = new TreeMap<>();
    private final int[] dx = {0, 1, 0, -1};
    private final int[] dy = {-1, 0, 1, 0};
    private static Random r = new Random();
    private Coordinate monster;
    private Coordinate exit;

    public Board(int width, int height, int xEntry, int yEntry, int xExit, int yExit, int propa) {
        this.WIDTH = width;
        this.HEIGHT = height;

        monster = new Coordinate(xEntry, yEntry);
        exit = new Coordinate(xExit, yEntry);

        initGrid(propa);
        generateBoard(xEntry, yEntry, xExit, yExit);
        setMonsterExit(xEntry, yEntry, xExit, yExit);
        cleanNextToExit(xExit,xEntry);

    }

    public void cleanNextToExit(int xExit, int yExit) {
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if ((i != 0 && j != 0) && GRID.get(new Coordinate(i, j)) != null && GRID.get(new Coordinate(i, j)).getInfoCell() == CellInfo.WALL) {
                    GRID.get(new Coordinate(i, j)).set('E', CellInfo.EMPTY);
                }
            }
        }
    }

    public Board(int width, int height, int propa) {
        this(width, height, r.nextInt(width), r.nextInt(height), r.nextInt(width), r.nextInt(height), propa);
        displayBoard();
    }

    
    private void initGrid(int propa) {
        Random r = new Random();
        int valueAlea;
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                valueAlea = r.nextInt(100);
                if (valueAlea > propa) {
                    this.GRID.put(new Coordinate(i,j), new Cell('E', new CellEvent(new Coordinate(i,j), CellInfo.EMPTY)));
                }else{
                    this.GRID.put(new Coordinate(i,j), new Cell('W', new CellEvent(new Coordinate(i,j), CellInfo.WALL)));
   
                }
            }
        }
    }
    
    public void displayBoard() {
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                System.out.print(this.GRID.get(new Coordinate(i,j)).getName() + " ");
                
            }
            System.out.println();
        }
    }

    
    
    private void generateBoard(int xEntry, int yEntry, int xExit, int yExit) {
        int[] directions = {0, 1, 2, 3};
            for (int direction : directions) {
                int nx = xEntry + dx[direction] * 2;
                int ny = yEntry + dy[direction] * 2;
        
            if (estValide(nx, ny, xExit, yExit) && !estDeadEnd(nx, ny)) {
                this.GRID.put(new Coordinate(xEntry + dx[direction], yEntry + dy[direction]), new Cell('E', new CellEvent(new Coordinate(xEntry + dx[direction], yEntry + dy[direction]), CellInfo.EMPTY)));
                this.GRID.put(new Coordinate(nx, ny), new Cell('E', new CellEvent(new Coordinate(nx, ny), CellInfo.EMPTY)));
                generateBoard(nx, ny, xExit, yExit);
            }
        }
    }

    public boolean estDansLeTab(int x, int y){
        return (x >= 0 && y >= 0) && (x < HEIGHT && y < WIDTH);
    }

    private boolean estDeadEnd(int x, int y) {
        int[] directions = {0, 1, 2, 3};
        int count = 0;
    
        for (int i = 0; i < directions.length; i++) {
            int nx = x + dx[directions[i]];
            int ny = y + dy[directions[i]];
    
            if (estValide(nx, ny)) {
                count++;
            }
        }
    
        return count <= 1;
    }

    public boolean estValide(int x, int y){
        return x > 0 && x < WIDTH - 1 && y > 0 && y < HEIGHT - 1;
    }


    
    private void melangerDirections(int[] directions) {
        Random random = new Random();
        for (int i = directions.length - 1; i > 0; i--) {
            int index = random.nextInt(i + 1);
            int temp = directions[index];
            directions[index] = directions[i];
            directions[i] = temp;
        }
    }
    
    private boolean estValide(int x, int y, int xExit, int yExit) {
        return x > 0 && x < WIDTH - 1 && y > 0 && y < HEIGHT - 1 &&
               (x != xExit || y != yExit) && estDansLeTab(x,y) && this.GRID.get(new Coordinate(x,y)).getInfoCell() == CellInfo.WALL;
    }

    public void setMonsterExit(int xEntry, int yEntry, int xExit, int yExit){
        this.GRID.put(new Coordinate(xEntry,yEntry),new Cell('M', new CellEvent(new Coordinate(xEntry,yEntry), CellInfo.MONSTER)));
        this.GRID.put(new Coordinate(xExit,yExit),new Cell('X', new CellEvent(new Coordinate(xExit,yExit), CellInfo.EXIT)));
    }
            
        
    public static void main(String[] args) {
        int WIDTH = 15;
        int HEIGHT = 11;
        int xEnty = 10;
        int yEntry = 8;
        int xExit = 2;
        int yExit = 2;
        int propa = 100;
        
        Board labyrinthe = new Board(WIDTH, HEIGHT, xEnty, yEntry, xExit, yExit, propa);
        labyrinthe.displayBoard();
    }
    
    private TreeMap<Coordinate, Cell> getBoard(){
        return this.GRID;
    }
    
    
    public int getWIDTH() {
        return WIDTH;
    }

    public int getHEIGHT() {
        return HEIGHT;
    }
    
    public TreeMap<Coordinate, Cell> getGRID() {
        return GRID;
    }

    private Coordinate getMonsterCoordinate(){
        return this.monster;
    }

    private Coordinate getExitCoordinate(){
        return this.exit;
    }

    private List<Coordinate> getWalls(){
        List<Coordinate> list = new ArrayList<>();

        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                if (GRID.get(new Coordinate(i,j)).getInfoCell() == CellInfo.WALL) {
                    list.add(new Coordinate(i,j));                    
                }
            }
        }
        return list;
    }

    private List<Coordinate> getEmptys(){
        List<Coordinate> list = new ArrayList<>();

        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                if (GRID.get(new Coordinate(i,j)).getInfoCell() == CellInfo.EMPTY) {
                    list.add(new Coordinate(i,j));                    
                }
            }
        }
        return list;
    }
}