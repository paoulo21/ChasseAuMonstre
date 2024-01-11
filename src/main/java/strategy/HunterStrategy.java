package main.java.strategy;

import java.util.Random;

import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.Cell;
import main.java.Coordinate;

/**
 * <p>La classe qui initialise la stratégie du chasseur.</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class HunterStrategy implements IHunterStrategy{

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
     * Permet de récupérer la grille de Cell
     * @return la grille de Cell
     */
    public Cell[][] getGrid() {
        return this.grid;
    }

    /**
     * Permet de modifier la grille de Cell
     * @param grid la grille de Cell
     */
    public void setGrid(Cell[][] grid) {
        this.grid = grid;
    }

    /**
     * Retourne la dimension x de la grille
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

    @Override
    public Coordinate play() {
        Random r = new Random();
        int x = r.nextInt(DEFAULT);
        int y = r.nextInt(DEFAULT);
        return new Coordinate(x, y);
    }

    @Override
    public void update(ICellEvent arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }
        
}
