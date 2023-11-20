package main.javafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import main.java.Game;
import main.java.Observer;
import main.java.Subject;

public class PlayTurn extends Application implements Observer{
	Stage stage;
	/**
     * Le plateau de jeu
	 * @see GameBoard
	 */
	GameBoard gb;
    Game g;
    HunterView hv;
    MonsterView mv;
    boolean hunterView = false;
    Menu menu;

    @Override
    public void start(Stage stage) {
        menu = new Menu();
        menu.setOnHiding(e -> startGame());
        menu.show();
    }

    public static void main(String[] args) {
        launch();
    }

	@Override
	public void update(Subject subj) {
        if (g.getTurn() > 2 && g.isFinish() ){
            mv.showPopup(g.finishGame());
            hv.show();
            mv.show();
        } else {
            stage = hunterView ? mv : hv;
            Stage oldStage = hunterView ? hv : mv;
            openModalWindow(stage, oldStage);
            hunterView = !hunterView;
        }
	}

	@Override
	public void update(Subject subj, Object data) {
		// TODO Auto-generated method stub
		
	}

    /**
     * <p>Ouvre une fenêtre modale</p>
     * @param newStage Le nouveau stage à afficher
     * @param oldStage L'ancien stage à cacher
     * @see Stage
     */
    private void openModalWindow(Stage newStage, Stage oldStage) {
        oldStage.hide(); // Cacher l'ancien stage d'abord

        Stage modalStage = new Stage();
        modalStage.initModality(Modality.APPLICATION_MODAL);
        modalStage.initStyle(StageStyle.UTILITY);
        modalStage.setAlwaysOnTop(true);
        VBox modalLayout = new VBox(20);
        modalLayout.setAlignment(Pos.CENTER);
        Scene modalScene = new Scene(modalLayout, 180, 80);
        Label modalLabel = new Label("Tour "+ g.getTurn() +"  Au " + (!hunterView ? "chasseur" : "monstre") + " de jouer !");
        Button okButton = new Button("OK");

        okButton.setOnAction(event -> {
            modalStage.close();
            newStage.show(); // Afficher le nouveau stage
        });

        modalLayout.getChildren().addAll(modalLabel, okButton);
        modalStage.setScene(modalScene);
        modalStage.showAndWait();
    }
    public void startGame(){
        g = menu.game;
        hv = new HunterView(g);
        mv = new MonsterView(g);
        g.attach(hv);
        g.attach(mv);
        g.attach(this);
        mv.show();
    }

}
