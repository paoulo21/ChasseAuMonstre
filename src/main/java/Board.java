package main.java;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.exception.InvalidCoordinateException;

public class Board {

    private final int WIDTH;
    private final int HEIGHT;
    private TreeMap<Coordinate, Cell> grid = new TreeMap<>();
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

        initgrid(propa);
        generateBoard(xEntry, yEntry, xExit, yExit);
        setMonsterExit(xEntry, yEntry, xExit, yExit);
        cleanNextToExit(xExit,xEntry);

    }

    public Board(int width, int height, int propa) {
        this(width, height, r.nextInt(width), r.nextInt(height), r.nextInt(width), r.nextInt(height), propa);
        displayBoard();
    }

    public Board(int width, int height, TreeMap<Coordinate,Cell> map) {
        this.WIDTH  =width;
        this.HEIGHT = height;
        this.grid = map;
    }



    public void cleanNextToExit(int xExit, int yExit) {
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if ((i != 0 && j != 0) && grid.get(new Coordinate(i, j)) != null && grid.get(new Coordinate(i, j)).getInfoCell() == CellInfo.WALL) {
                    grid.get(new Coordinate(i, j)).set('E', CellInfo.EMPTY);
                }
            }
        }
    }

    
    private void initgrid(int propa) {
        Random r = new Random();
        int valueAlea;
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                valueAlea = r.nextInt(100);
                if (valueAlea > propa) {
                    this.grid.put(new Coordinate(i,j), new Cell('E', new CellEvent(new Coordinate(i,j), CellInfo.EMPTY)));
                }else{
                    this.grid.put(new Coordinate(i,j), new Cell('W', new CellEvent(new Coordinate(i,j), CellInfo.WALL)));
   
                }
            }
        }
    }
    
    public void displayBoard() {
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                try {
                    System.out.print(this.grid.get(new Coordinate(i,j)).getName());
                    
                } catch (Exception e) {
                   System.out.println("NULL");
                }
                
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
                this.grid.put(new Coordinate(xEntry + dx[direction], yEntry + dy[direction]), new Cell('E', new CellEvent(new Coordinate(xEntry + dx[direction], yEntry + dy[direction]), CellInfo.EMPTY)));
                this.grid.put(new Coordinate(nx, ny), new Cell('E', new CellEvent(new Coordinate(nx, ny), CellInfo.EMPTY)));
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
               (x != xExit || y != yExit) && estDansLeTab(x,y) && this.grid.get(new Coordinate(x,y)).getInfoCell() == CellInfo.WALL;
    }

    public void setMonsterExit(int xEntry, int yEntry, int xExit, int yExit){
        this.grid.put(new Coordinate(xEntry,yEntry),new Cell('M', new CellEvent(new Coordinate(xEntry,yEntry), CellInfo.MONSTER)));
        this.grid.put(new Coordinate(xExit,yExit),new Cell('X', new CellEvent(new Coordinate(xExit,yExit), CellInfo.EXIT)));
    }
            
        
    
    public TreeMap<Coordinate, Cell> getBoard(){
        return this.grid;
    }
    
    
    public int getWIDTH() {
        return WIDTH;
    }

    public int getHEIGHT() {
        return HEIGHT;
    }
    
    public TreeMap<Coordinate, Cell> getgrid() {
        return grid;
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
                if (grid.get(new Coordinate(i,j)).getInfoCell() == CellInfo.WALL) {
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
                if (grid.get(new Coordinate(i,j)).getInfoCell() == CellInfo.EMPTY) {
                    list.add(new Coordinate(i,j));                    
                }
            }
        }
        return list;
    }



    
    public static Board convertFileToCharArray2D(String filePath) throws InvalidCoordinateException {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            int numRows = 0;
            int maxRowLength = 0;
            String line;

            while ((line = reader.readLine()) != null) {
                numRows++;
                if (line.length() > maxRowLength) {
                    maxRowLength = line.length();
                }
            }

            reader.close();
            reader = new BufferedReader(new FileReader(filePath));
            TreeMap<Coordinate,Cell> map = new TreeMap<>();

            int row = 0;
            int col = 0;
            while ((line = reader.readLine()) != null) {
                char[] charArray = line.toCharArray();
                for (int i = 0; i < charArray.length; i++) { 
                    map.put(new Coordinate(row,i) , convertCarToCell(charArray[i], new Coordinate(row,i)));
                    col++;
                }
                row++;
            }

            reader.close();
            Board board = new  Board(maxRowLength, row, map);
            if(isValidBoard(board)){
                return board;
            }
            throw new InvalidCoordinateException("Un element est manquant sur la carte");
             

        } catch (IOException e) {
            e.printStackTrace();
            return null; // En cas d'erreur de lecture du fichier
        }
    }

    public static boolean isValidBoard(Board board){
        boolean monster = false;
        boolean exit = false;

        for (int i = 0; i < board.HEIGHT; i++) {
            for (int j = 0; j < board.WIDTH; j++) {
                if (board.getBoard().get(new Coordinate(i,j)).getInfoCell() == CellInfo.MONSTER) {
                    monster = true;
                }
                if (board.getBoard().get(new Coordinate(i,j)).getInfoCell() == CellInfo.EXIT) {
                    exit = true;
                }
            }
        }

        return monster && exit;
    }

    public static Cell convertCarToCell(char car, Coordinate coo){
        if (car == '#' || car == 'W') {
            return new Cell('W', new CellEvent(coo, CellInfo.WALL));
        }
        if (car == 'M' || car == 'm') {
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
        Board b = convertFileToCharArray2D("src/main/resources/mapTexte");

        b.displayBoard();
        
    }

}