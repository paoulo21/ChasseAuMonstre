package main.javafx;

import javafx.application.Application;
import javafx.stage.Stage;

public class Play extends Application{
    



    @Override
    public void start(Stage arg0) throws Exception {
        new MonsterView();
        new HunterView();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
