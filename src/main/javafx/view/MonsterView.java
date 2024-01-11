package main.javafx.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import javafx.scene.effect.Lighting;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import main.java.*;
import main.java.strategy.MonsterStrategy;
import main.javafx.party.PlateauStage;

/**
 * <p>La classe qui initialise la vue du monstre.</p>
 * @see PlateauStage
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class MonsterView extends PlateauStage {
    /**
     * Attribut permettant de stocker la ligne du monstre
     */
    private int monsterRow;
    /**
     * Attribut permettant de stocker la colonne du monstre
     */
    private int monsterCol;
    /**
     * Attribut permettant de savoir si le monstre a bougé
     */
    private boolean hasMoved; 
    /**
     * Attribut permettant de savoir si le monstre peut bouger
     */
    private boolean printPossibleMove = false;
    /**
     * Attribut permettant de savoir si on affiche les images ou non
     */
    private boolean img;
    /**
     * Constante permettant de stocker le nom des images des directions
     */
    private static final String[] DIRECTION = new String[]{"up.gif", "left.gif", "right.gif", "down.gif"};

    /** 
     * Constante permettant de stocker le nom du monstre
     */
    private static final String MON = "Monster";

    /**
     * Liste des Case visible
     */
    private List<Coordinate> visible = new ArrayList<>();

    private Lighting lighting = new Lighting();

    /**
     * Constructeur avec un parametre Game
     * @param game le jeu
     */
    public MonsterView(Game game) {
        super(game);
        this.img = PlateauStage.getIsImg();
        this.monsterCol = game.getMonsterCoordinate().getCol();
        this.monsterRow = game.getMonsterCoordinate().getRow();
        initializePlateau(MON);
        initializeMonsterView();




        displayWall();
        displayEmpty();
        displayExit();
        displayMonster();

        if (game.getFog()>0) {
            seeNewCells(game.getFog());
            displayFog();
        }

        this.setOnShown(e -> {
            hasMoved = false;
            buttonChangeTurn.setVisible(false);
            if (super.game.isMonsterAI()) {
                moveAi();
            }
            if (super.game.getHunter().getLastShoot() != null) {
                Coordinate coo = super.game.getHunter().getLastShoot();
                getLastShoot(coo.getRow(),coo.getCol());
            }
        });
    }

    

    /**
     * Constructeur avec deux parametres qui sont les Coordonnées
     * @param monsterRow coordonnée de la ligne
     * @param monsterCol coordonnée de la colonne
     */
    public MonsterView(int monsterRow, int monsterCol) {
        this.monsterCol = monsterCol;
        this.monsterRow = monsterRow;
        initializePlateau(MON);
        initializeMonsterView();
    }
    /**
     * Constructeur par défaut
     */
    public MonsterView() {
        super();
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
        initializePlateau(MON);
        initializeMonsterView();
    }

    /**
     * Fonction qui permet d'afficher le monstre
     */
    private void displayMonster() {
        if(img){
            setRecImage(monsterRow, monsterCol, this.getStringPathTexturePack() + "monster.gif");
        }else{
            setRecColor(monsterRow, monsterCol, Color.RED);
        }

    }

    /**
     * Affiche les murs
     */
    private void displayWall() {
        for(int i = 0; i < super.game.getWallCoordinate().size(); i++){
            try{
                if(img){
                    setRecImage(super.game.getWallCoordinate().get(i).getRow(), super.game.getWallCoordinate().get(i).getCol(), this.getStringPathTexturePack() + "wall.gif");
                } else {
                    setRecColor(super.game.getWallCoordinate().get(i).getRow(), super.game.getWallCoordinate().get(i).getCol(), Color.GRAY);
                }
            }catch(Exception e){
                setRecColor(super.game.getWallCoordinate().get(i).getRow(), super.game.getWallCoordinate().get(i).getCol(), Color.GRAY);
            }
        }
    }

    /**
     * Affiche la sortie
     */
    private void displayExit() {
        Coordinate c = new Coordinate(super.game.whereExit().getRow(), super.game.whereExit().getCol());
        if(img){
            setRecImage(c.getRow(), c.getCol(), this.getStringPathTexturePack() + "exit.gif");
        }else{
            setRecColor(c.getRow(), c.getCol(), Color.BLUE);
        }

    }

    /**
     * Affiche les cellules vide
     */
    private void displayEmpty() {
        List<Coordinate> coo = super.game.getEmpty();
        for (int i = 0; i < coo.size(); i++) {
            try{
                if(img){
                    setRecImage(coo.get(i).getRow(), coo.get(i).getCol(), this.getStringPathTexturePack() + "empty.gif");
                } else
                    super.setRecColor(coo.get(i).getRow(), coo.get(i).getCol(), Color.WHITE);
            }catch(Exception e){
                super.setRecColor(coo.get(i).getRow(), coo.get(i).getCol(), Color.WHITE);
            }
        }
    }


    /**
     * Fonction qui permet de générer les cases (pas terminer)
     */
    private void generateNearbyCell() {
        Coordinate[] listCoo  = super.game.generatePossibleMove();
        if(printPossibleMove){
            for (int i = 0; i < listCoo.length ; i++) {
                Coordinate coo = listCoo[i];
                int adjRow = coo.getRow();
                int adjCol = coo.getCol();
                if (super.game.getCell(adjRow, adjCol) != null && super.game.getCell(adjRow, adjCol).getInfoCell().equals(CellInfo.EMPTY)){
                    if(coo.getRow() == adjRow && coo.getCol() == adjCol){
                        super.setRecImage(coo.getRow(), coo.getCol(), this.getStringPathTexturePack() +  DIRECTION[i]);
                    }
                }
            }
        }else{
            this.displayEmpty();
        }
    }

    /**
     * Permet d'initialiser la vue du monstre
     */
    public void initializeMonsterView() {
        this.monsterRow = super.game.getMonsterCoordinate().getRow();
        this.monsterCol = super.game.getMonsterCoordinate().getCol();
    }

    /**
     * @param toRow La ligne de la cellule de destination du monstre
     * @param toCol La colonne de la cellule de destination du monstre
     */
    public void moveMonster(int toRow, int toCol) {
        if (game.isGameOver()) {
            showPopup("La partie est terminé !");
        } else {
            /*if (Objects.equals(game.whereExit(), new Coordinate(toRow, toCol))) {
                game.setWinMonster(true);
                buttonChangeTurn.setVisible(true);
            }*/

            if (!super.game.getIsTurnHunter() && !hasMoved) {
                if (super.game.moveMonster(toRow, toCol)) {
                    if (isImage) {
                        super.setRecImage(this.monsterRow, this.monsterCol, pathPack + "empty.gif");
                        super.setRecImage(toRow, toCol, pathPack + "monster.gif");
                    } else {
                        super.setRecColor(this.monsterRow, this.monsterCol, Color.WHITE);
                        super.setRecColor(toRow, toCol, Color.RED);
                    }
                    this.monsterRow = toRow;
                    this.monsterCol = toCol;
                    buttonChangeTurn.setVisible(true);
                    this.hasMoved = true;
                    //game.getMonster().addCoordinate(toCol,toRow);
                }
            } else {
                showPopup("C'est pas ton tour !!! ");
            }
        }
    }

    /** 
     * Permet a l'IA de se deplacer
     */
    public void moveAi(){
        super.game.getMonster().monsterStrategy = new MonsterStrategy(super.game);
        Coordinate toMove = super.game.getMonster().getMonsterStrategy().play();

        System.out.println("X:" + this.monsterRow + "Y:" + this.monsterCol);
        System.out.println("to X:" + toMove.getRow() + "to Y:" + toMove.getCol());
        System.out.println("Sortie : X:" + super.game.getCoordinateCellInfo(CellInfo.EXIT).getRow() + "Y:" + super.game.getCoordinateCellInfo(CellInfo.EXIT).getCol());
        System.out.println("Tour:" + super.game.getTurn());
        System.out.println(super.game.getMonster().getMonsterStrategy().getParcours());

        List<Coordinate> wall = super.game.getWallCoordinate();
        System.out.println(wall);
        this.moveMonster(toMove.getRow(),toMove.getCol());
        hasMoved = true;
        System.out.println("Jai bougé");
    }


    protected void handleCellClick(int row, int col) {
        Coordinate clickedCoordinate = new Coordinate(row, col); 
        Cell clickedCell = gameTreeMap.get(clickedCoordinate);
        moveMonster(row, col);
    }

    /**
     * Genere les case visible avec le brouillard
     * @param range
     */
    public void seeNewCells(int range) {

        for (int x = 0; x <= range; x++) {
            for (int y = 0; y <= range - x; y++) {
                visible.add(new Coordinate(monsterRow + x, monsterCol + y)); // Quadrant 1

                if (x != 0) {
                    visible.add(new Coordinate(monsterRow - x, monsterCol + y)); // Quadrant 2 (avoid duplicate if x is 0)
                }

                if (y != 0) {
                    visible.add(new Coordinate(monsterRow + x, monsterCol - y)); // Quadrant 3 (avoid duplicate if y is 0)
                    visible.add(new Coordinate(monsterRow - x, monsterCol - y)); // Quadrant 4 (avoid duplicate if x and y are 0)
                }
            }
        }

    }
    /**
     * Affcihe le brouillard
     */
     public void displayFog(){
         for(Coordinate c : super.game.getGameTreeMap().keySet()){
             if (!visible.contains(c))
                 setRecColor(c.getRow(), c.getCol(), Color.BLACK);
         }
     }
    @Override
    public void update(Subject subj) {
        super.update(subj);
        seeNewCells(game.getFog());
        displayWall();
        displayEmpty();
        if(!game.isFinish())
            displayExit();
        displayMonster();

        if (game.getFog()>0) {
            seeNewCells(game.getFog());
            displayFog();
        }
    }

    public void getLastShoot(int row, int col){

        for (int i = 0; i < grid.getChildren().size(); i++) {
            if (GridPane.getRowIndex(grid.getChildren().get(i)) == row && GridPane.getColumnIndex(grid.getChildren().get(i)) == col && grid.getChildren().get(i) instanceof StackPane stackPane) {
                ((Rectangle) stackPane.getChildren().get(0)).setEffect(lighting);
            }
        }
    }
}