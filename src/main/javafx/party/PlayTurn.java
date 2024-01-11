package main.javafx.party;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import main.java.Game;
import main.java.Observer;
import main.java.Subject;
import main.javafx.view.HunterView;
import main.javafx.view.MonsterView;
import main.javafx.visual.Menu;

import java.util.Optional;

public class PlayTurn extends Application implements Observer{
	Stage stage;
	/**
     * Le plateau de jeu
	 * @see GameBoard
	 */
	GameBoard gb;
    /**
     * 
     */
    Game game;

    Game currentSettings;
    /**
     * La vue du chasseur
     */
    HunterView hv;
    /**
     * La vue du monstre
     */
    MonsterView mv;
    /**
     * Attribut permettant de savoir si c'est au tour du chasseur ou du monstre
     */
    boolean isHv = false;
    /**
     * Le menu
     */
    Menu menu;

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
        Label modalLabel = new Label("Tour "+ game.getTurn() +"  Au " + (!isHv ? "chasseur" : "monstre") + " de jouer !");
        modalLabel.setFont(Menu.loadFont("fontnotfound", Menu.DEFAULT_FONT_SIZE));
        Button okButton = new Button("OK");
        okButton.setFont(Menu.loadFont("fontnotfound", Menu.DEFAULT_FONT_SIZE));

        okButton.setOnAction(event -> {
            modalStage.close();
            newStage.show(); // Afficher le nouveau stage
        });

        modalLayout.getChildren().addAll(modalLabel, okButton);
        modalStage.setScene(modalScene);
        modalStage.showAndWait();
    }

    /**
     * Lance un partie
     */
    public void startGame(){
        game = currentSettings;
        //game.resetGame();
        hv = new HunterView(game);
        mv = new MonsterView(game);
        game.attach(hv);
        game.attach(mv);
        game.attach(this);
        stage = mv;
        isHv = false;
        mv.show();
    }

    @Override
    public void start(Stage stage) {
        openMenu();
    }

    /**
     * Ouvre le menu de parametres
     */
    private void openMenu() {
        menu = new Menu(this);
        menu.show();
    }

    /** 
     * Lance la partie depuis le menu
     */
    public void startGameFromMenu() {
        currentSettings = Menu.getGame();
        startGame();
    }

    /**
     * Ouvre une pop de confiramtion
     */
    private void openConfirmationModal() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation");
        confirm.setHeaderText("Voulez-vous relancer avec les mêmes paramètres ?");
        confirm.setContentText("Choisissez votre option.");

        ButtonType restartGame = new ButtonType("Relancer");
        ButtonType menuButton = new ButtonType("Menu");
        confirm.getButtonTypes().setAll(restartGame, menuButton);
        game.detach(hv);
        game.detach(mv);
        Menu.setGame(new Game());
        Optional<ButtonType> result = confirm.showAndWait();
        hv.close();
        mv.close();
        if (result.isPresent() && result.get() == restartGame) {
            startGame();
        } else {
            openMenu();
        }

    }

    @Override
	public void update(Subject subj) {
        if (game.isFinish() ){
            mv.showPopup(game.finishGame());
            hv.show();
            mv.show();
            game.setGameOver(true);
            openConfirmationModal();
        } else {
            stage = isHv ? mv : hv;
            Stage oldStage = isHv ? hv : mv;
            openModalWindow(stage, oldStage);
            isHv = !isHv;
        }
	}

	@Override
	public void update(Subject subj, Object data) {
		// TODO Auto-generated method stub
		
	}
    
    public static void main(String[] args) {
        launch();
    }
}


