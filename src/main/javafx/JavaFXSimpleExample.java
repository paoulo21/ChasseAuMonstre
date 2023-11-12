package main.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import main.java.Game;
import main.java.Observer;
import main.java.Subject;

public class JavaFXSimpleExample extends Application implements Observer{
	Stage stage;
	GameBoard p;
    Game g;
    HunterView hv;
    MonsterView mv;
    boolean hunterView = true;

    @Override
    public void start(Stage stage) {
    	 g = new Game(5);
         hv = new HunterView(g);
         mv = new MonsterView(g);
         g.attach(hv);
         g.attach(mv);
         g.attach(this);
         hv.show();
    }

    public static void main(String[] args) {
        launch();
    }

	@Override
	public void update(Subject subj) {
		stage = hunterView ? mv : hv;
        Stage oldStage = hunterView ? hv : mv;
        openModalWindow(stage,oldStage);
        hunterView = !hunterView;
	}

	@Override
	public void update(Subject subj, Object data) {
		// TODO Auto-generated method stub
		
	}

    private void openModalWindow(Stage newStage, Stage oldStage) {
        oldStage.hide(); // Cacher l'ancien stage d'abord

        Stage modalStage = new Stage();
        modalStage.initModality(Modality.APPLICATION_MODAL);
        modalStage.initStyle(StageStyle.UTILITY);

        VBox modalLayout = new VBox(20);
        Scene modalScene = new Scene(modalLayout, 300, 150);
        Label modalLabel = new Label("Passer au tour suivant");
        Button okButton = new Button("OK");

        okButton.setOnAction(event -> {
            modalStage.close();
            newStage.show(); // Afficher le nouveau stage
        });

        modalLayout.getChildren().addAll(modalLabel, okButton);
        modalStage.setScene(modalScene);
        modalStage.showAndWait();
    }

}
