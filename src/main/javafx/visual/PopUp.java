package main.javafx.visual;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PopUp {
    
    Button closeButton;
    /**
     * Ouvre un Pop Up avec un Texte
     * @param text texte qui va s'afficher dans la Pop Up
     */
    public PopUp(String text){
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Règles du jeu");
        VBox popupVBox = new VBox(10);
        popupStage.setResizable(false);
        popupStage.setWidth(800);
        popupStage.setHeight(800);

        Label textArea = new Label(text);
        textArea.setWrapText(true);

        closeButton = new Button("Fermer");
        closeButton.setOnAction(e -> popupStage.close());
        popupVBox.setSpacing(20);
        popupVBox.setAlignment(Pos.CENTER);
        popupVBox.getChildren().addAll(textArea, closeButton);

        Scene popupScene = new Scene(popupVBox, 300, 200);
        popupStage.setScene(popupScene);
        popupStage.showAndWait();
    }

    /**
     * Ouvre un Pop Up avec un Texte (sous forme de Label)
     * @param label texte qui va s'afficher dans la Pop Up
     */
    public PopUp(Label label){
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Règles du jeu");
        VBox popupVBox = new VBox(10);
        popupStage.setResizable(false);
        popupStage.setWidth(800);
        popupStage.setHeight(800);

        Label textArea = label;
        textArea.setWrapText(true);

        closeButton = new Button("Fermer");
        closeButton.setFont(Menu.loadFont("testquimarchepas", Menu.DEFAULT_FONT_SIZE));
        closeButton.setOnAction(e -> popupStage.close());
        popupVBox.setSpacing(20);
        popupVBox.setAlignment(Pos.CENTER);
        popupVBox.getChildren().addAll(textArea, closeButton);

        Scene popupScene = new Scene(popupVBox, 300, 200);
        popupStage.setScene(popupScene);
        popupStage.showAndWait();
    }

    
    public Button getButton(){
        return this.closeButton;
    }
}
