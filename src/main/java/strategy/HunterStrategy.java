package main.java.strategy;

import java.util.Random;

import fr.univlille.iutinfo.cam.player.hunter.IHunterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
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
     * Grille de Cell a 2 dimensions
     * @see Cell
     */
    private Cell[][] grid;
    
    /**
     * <p>Constructeur de la classe HunterStrategy</p>
     * Permet de créer la grille de Cell, avec les dimensions données en paramètre
     * @param rows coordonnées X
     * @param cols coordonnées Y
     */
    public HunterStrategy(int rows, int cols) {
        grid = new Cell[rows][cols];
    }

    /**
     * Le constructeur par défaut de la classe HunterStrategy
     */
    public HunterStrategy() {}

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
     * Permet de créer une grille de Cell vide (toutes les cases sont vides)
     * PAS FONCTIONNEL
     * @param nbRows nombre de lignes
     * @param nbCols nombre de colonnes
     */
    public void initialize(int nbRows,int nbCols) {
        grid = new Cell[nbRows][nbCols];
    }

    @Override
    public Coordinate play() {
        Random r = new Random();
        int x = r.nextInt(grid.length);
        int y = r.nextInt(grid.length);
        return new Coordinate(x, y);
    }

    @Override
    public void update(ICellEvent arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }
        
}
