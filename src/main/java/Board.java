package main.java;
import java.time.Year;
import java.util.Random;
import java.util.TreeMap;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

public class Board {

    private final int WIDTH;
    private final int HEIGHT;
    private final TreeMap<Coordinate, Cell> GRID = new TreeMap<>();
    private final int[] dx = {0, 1, 0, -1};
    private final int[] dy = {-1, 0, 1, 0};

    public Board(int width, int height, int xEntry, int yEntry, int xExit, int yExit, int propa) {
        this.WIDTH = width;
        this.HEIGHT = height;
        
        initGrid(propa);
        generateBoard(xEntry, yEntry, xExit, yExit);

    }

    private void initGrid(int propa) {
        Random r = new Random();
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                if (r.nextInt(100) > propa) {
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

        this.GRID.put(new Coordinate(xEntry,yEntry), new Cell('M', new CellEvent(new Coordinate(xEntry,yEntry), CellInfo.MONSTER)));
        this.GRID.put(new Coordinate(xExit,yExit), new Cell('X', new CellEvent(new Coordinate(xExit,yExit), CellInfo.EXIT)));

        int[] directions = {0, 1, 2, 3};
        melangerDirections(directions);

        for (int direction : directions) {
            int nx = xEntry + dx[direction] * 2;
            int ny = yEntry + dy[direction] * 2;

            if (estValide(nx, ny, xExit, yExit)) {
                this.GRID.put(new Coordinate(xEntry + dx[direction],yEntry + dy[direction]), new Cell('E', new CellEvent(new Coordinate(xEntry + dx[direction],yEntry + dy[direction]), CellInfo.EMPTY)));
                generateBoard(nx, ny, xExit, yExit);
            }
        }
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
               (x != xExit || y != yExit) && this.GRID.get(new Coordinate(x,y)) !=null && this.GRID.get(new Coordinate(x,y)).getInfoCell() == CellInfo.WALL;
    }


    private TreeMap<Coordinate, Cell> getBoard(){
        return this.GRID;
    }


    public static void main(String[] args) {
        int WIDTH = 15;
        int HEIGHT = 11;
        int xEnty = 1;
        int yEntry = 1;
        int xExit = 5;
        int yExit = 5;
        int propa = 100;

        Board labyrinthe = new Board(WIDTH, HEIGHT, xEnty, yEntry, xExit, yExit, propa);
        labyrinthe.displayBoard();
    }


}