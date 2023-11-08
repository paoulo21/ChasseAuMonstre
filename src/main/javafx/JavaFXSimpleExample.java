package main.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import main.java.Game;
import main.java.Observer;
import main.java.Subject;

public class JavaFXSimpleExample extends Application implements Observer{
	Stage stage;
	Plateau p;
    Game g;
    HunterView hv;
    MonsterView mv;
    boolean hunterView;

    @Override
    public void start(Stage stage) {
    	 g = new Game(5);
         hv = new HunterView(g);
         mv = new MonsterView(g);
         g.attach(hv);
         g.attach(mv);
         stage = hv;
         stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

	@Override
	public void update(Subject subj) {
		stage = hunterView ? hv : mv;
	}

	@Override
	public void update(Subject subj, Object data) {
		// TODO Auto-generated method stub
		
	}

}
