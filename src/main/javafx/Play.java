package main.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import main.java.Game;

/**
 * <p>La class permet de jouer au jeu</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public class Play extends Application{
    Plateau p;
    Game g;
    HunterView hv;
    MonsterViewTMP mv;



    @Override
    public void start(Stage arg0) throws Exception {
        g = new Game(5);
        hv = new HunterView(g);
        mv = new MonsterViewTMP(g);
        g.attach(hv);
        g.attach(mv);
        hv.show();
        mv.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
