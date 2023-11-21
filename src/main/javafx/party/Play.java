package main.javafx.party;

import javafx.application.Application;
import javafx.stage.Stage;
import main.java.Game;
import main.javafx.view.HunterView;
import main.javafx.view.MonsterView;

/**
 * <p>La class permet de jouer au jeu</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Play extends Application{
    /**
     * Le plateau de jeu
     */
    GameBoard gb;
    /**
     * Le jeu
     */
    Game game;
    /**
     * La vue du chasseur
     */
    HunterView hv;
    /**
     * La vue du monstre
     */
    MonsterView mv;


    /**
     * Fonction permettant de lancer le jeu
     */
    @Override
    public void start(Stage arg0) throws Exception {
        game = new Game(5);
        hv = new HunterView(game);
        mv = new MonsterView(game);
        game.attach(hv);
        game.attach(mv);
        hv.show();
        mv.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
