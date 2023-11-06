package main.java;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;

/**
 * <p>La classe qui initialise la stratégie du chasseur.</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class HunterStrategy {

    /**
     * Dimension X de la grille
     */
    private int rows;
    /**
     * Dimension Y de la grille
     */
    private int cols;
    /**
     * Grille de Cell a 2 dimensions
     * @see Cell
     */
    private Cell[][] grid;
    /**
     * Constantes pour la dimension par défaut de la grille
     */
    private static final int DEFAULT = 10;
    /**
     * Constantes pour la dimension maximale de la grille
     */
    private static final int MAX = 40;

    /**
     * <p>Constructeur de la classe HunterStrategy</p>
     * Permet de créer la grille de Cell, avec les dimensions données en paramètre (en vérifiant que les dimensions sont correctes)
     * @param rows coordonnées X
     * @param cols coordonnées Y
     */
    public HunterStrategy(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        if(rows <=DEFAULT){
            this.rows = DEFAULT;
        }
        if(rows >= MAX){
            this.rows = MAX;
        }
        if(cols <=DEFAULT){
            this.cols = DEFAULT;
        }
        if(cols >= MAX){
            this.cols = MAX;
        }
        this.grid = new Cell[rows][cols];
    }
    
    /**
     * <p>Constructeur par défaut de la classe HunterStrategy</p>
     * Permet de créer la grille de Cell, avec les dimensions par défaut (10x10)
     */
    public HunterStrategy() {
        this(DEFAULT,DEFAULT);
    }

    /**
     * @return la dimension X de la grille
     */
    public int getRows() {
        return this.rows;
    }

    /**
     * @return la dimension Y de la grille
     */
    public int getCols() {
        return this.cols;
    }

    /**
     * Permet de créer une grille de Cell vide (toutes les cases sont vides)
     * PAS FONCTIONNEL
     * @param nbRows nombre de lignes
     * @param nbCols nombre de colonnes
     */
    public void initialize(int nbRows,int nbCols) {
        for(int x =0; x < nbRows; x++){
            for(int y =0; y < nbCols; y++){
                //this.grid[x][y] = new Cell(new Coordinate(x,y),ICellEvent.CellInfo.EMPTY);
            }
        }
    }
        
}
