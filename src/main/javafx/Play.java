package main.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import main.java.Game;
import main.java.Hunter;
import main.java.Monster;

public class Play extends Application{
    Plateau p;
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
    }


    public static void main(String[] args) {
        launch(args);
    }
}
