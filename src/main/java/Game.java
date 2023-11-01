package main.java;

import java.util.Scanner;

public class Game {
    private Cell[][] cells;
    private Monster monster;
    private Hunter hunter;
    private final static int MAX_X = 10;
    private final static int MAX_Y = 10;

    public Game(Coordinate x, Coordinate y, Monster monster, Hunter hunter) {
        this.cells = new Cell[x.getRow()][y.getCol()];
        this.monster = monster;
        this.hunter = hunter;
    }

    public Game() {
        this.cells = new Cell[MAX_X][MAX_Y];
        this.monster = new Monster();
        this.hunter = new Hunter();
    }

    public Cell[][] getCells() {
        return this.cells;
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

    public void play(){
        //Scanner sc = new Scanner();
    }
}
