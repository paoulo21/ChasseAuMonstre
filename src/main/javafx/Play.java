package main.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import main.java.Game;

/**
 * <p>La class permet de jouer au jeu</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Play extends Application{
    GameBoard p;
    Game g;
    HunterView hv;
    MonsterView mv;



    @Override
    public void start(Stage arg0) throws Exception {
        g = new Game(5);
        hv = new HunterView(g);
        mv = new MonsterView(g);
        g.attach(hv);
        g.attach(mv);
        hv.show();
        mv.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
