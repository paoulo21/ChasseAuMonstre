package main.java.strategy;

import java.util.Random;

import fr.univlille.iutinfo.cam.player.monster.IMonsterStrategy;
import fr.univlille.iutinfo.cam.player.perception.ICellEvent;
import main.java.Coordinate;
import main.java.Game;

/**
 * <p>La classe qui gere la startégie du monstre.</p>
 * @see IMonsterStrategy
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class MonsterStrategy implements IMonsterStrategy{

    /**
     * la vue du monstre
     */
    private boolean[][] view;

    /**
     * la game en cours
     */
    public Game g;

    /**
     * <p>Le constructeur qui prends en paramètre un tableau à deux dimensions de boolean et une game</p>
     * @param view la vue du monstre
     * @param g la game du monstre
     */
    public MonsterStrategy(boolean[][] view, Game g){
        this.view = view;
        this.g = g;
    }

    /**
     * <p>Le constructeur par défaut de la classe MonsterStrategy</p>
     */
    public MonsterStrategy(){}


     /**
     * <p>La méthode qui permet de renvoyer la prochaine coordonée de déplacement de l'IA du monstre en mode facile</p>
     * @return la coordonée du prochain déplacement du monstre
     */
    public Coordinate playEasy(){
        Coordinate m = this.g.getMonsterCoordinate();
        Random r = new Random();
        int i;
        i = r.nextInt(4);
        if(i == 0 && view[m.getRow() + 1][m.getCol()]){
            return new Coordinate(m.getRow() + 1, m.getCol());
        }else if(i == 1 && view[m.getRow() ][m.getCol() + 1]){
            return new Coordinate(m.getRow() , m.getCol() + 1);
        }else if(i == 2 && view[m.getRow() - 1][m.getCol()]){
            return new Coordinate(m.getRow() - 1, m.getCol());
        }else if(i == 3 && view[m.getRow() ][m.getCol() - 1]){
            return new Coordinate(m.getRow(), m.getCol() - 1);
        }
        return null;     
    }

    /**
     * <p>La méthode permet de savoir si les coordonnées saisies sont dans la vue</p>
     * @return un boolean
     */
    boolean isValid(int x, int y){
        return view.length >= x && view.length >= y && x >= 0 && y >= 0;
    }

    /**
     * <p>La méthode qui va envoyer la coordonées de déplacement du monstre</p>
     * @return la coordonée du prochain déplacement du monstre
     */
    public Coordinate play() {
        Coordinate m = this.g.getMonsterCoordinate();
        Coordinate e = this.g.whereExit(); 
        int diffRow = m.getRow() - e.getRow();
        int diffCol = m.getCol() - e.getCol();
        if(diffRow < 0 && isValid(m.getRow() + 1,m.getCol()) && view[m.getRow() + 1][m.getCol()]){
            return new Coordinate(m.getRow() + 1, m.getCol());
        }else if((diffRow < 0 && diffCol < 0) && isValid(m.getRow() + 1,m.getCol() + 1) && view[m.getRow() + 1][m.getCol() + 1]){
            return new Coordinate(m.getRow() + 1, m.getCol() + 1);
        }else if((diffRow < 0 && diffCol > 0) && isValid(m.getRow() + 1,m.getCol() - 1) && view[m.getRow() + 1][m.getCol() - 1]){
            return new Coordinate(m.getRow() + 1, m.getCol() - 1);
        }else if(diffRow < 0 && isValid(m.getRow() + 1,m.getCol() + 1) && view[m.getRow() + 1][m.getCol() + 1]){
            return new Coordinate(m.getRow() + 1, m.getCol() + 1);
        }else if(diffRow > 0 && isValid(m.getRow() - 1,m.getCol()) && view[m.getRow() - 1][m.getCol()]){
            return new Coordinate(m.getRow() - 1, m.getCol());
        }else if((diffRow > 0 && diffCol < 0) && isValid(m.getRow() - 1,m.getCol() + 1) && view[m.getRow() - 1][m.getCol() + 1]){
            return new Coordinate(m.getRow() - 1, m.getCol() + 1);
        }else if((diffRow > 0 && diffCol > 0) && isValid(m.getRow() - 1,m.getCol() - 1) && view[m.getRow() - 1][m.getCol() - 1]){
            return new Coordinate(m.getRow() - 1, m.getCol() - 1);
        }else if(diffCol < 0 && isValid(m.getRow(),m.getCol() + 1) && view[m.getRow()][m.getCol() + 1]){
            return new Coordinate(m.getRow(), m.getCol() + 1);
        }else if(diffCol < 0 && isValid(m.getRow() + 1,m.getCol() + 1) && view[m.getRow() + 1][m.getCol() + 1]){
            return new Coordinate(m.getRow() + 1, m.getCol() + 1);
        }else if(diffCol < 0 && isValid(m.getRow() - 1,m.getCol() + 1) && view[m.getRow() - 1][m.getCol() + 1]){
            return new Coordinate(m.getRow() - 1, m.getCol() + 1);
        }else if(diffCol > 0 && isValid(m.getRow(),m.getCol() - 1) && view[m.getRow()][m.getCol() - 1]){
            return new Coordinate(m.getRow(), m.getCol() - 1);
        }else if(diffCol > 0 && isValid(m.getRow() + 1,m.getCol() - 1) && view[m.getRow() + 1][m.getCol() - 1]){
            return new Coordinate(m.getRow() + 1, m.getCol() - 1);
        }else if(diffCol > 0 && isValid(m.getRow() - 1,m.getCol() - 1) && view[m.getRow() - 1][m.getCol() - 1]){
            return new Coordinate(m.getRow() - 1, m.getCol() - 1);
        }
        return new Coordinate(0);
    }

    /**
     * <p>La méthode qui met à jour la vue de l'IA</p>
     * @param arg0 l'événement de la cellule
     */
    @Override
    public void update(ICellEvent arg0) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    /**
     * <p>La méthode qui initialise la vue du monstre</p>
     * @param arg0 la vue du monstre
     */
    @Override
    public void initialize(boolean[][] arg0) {
        this.view = arg0;
    }
}