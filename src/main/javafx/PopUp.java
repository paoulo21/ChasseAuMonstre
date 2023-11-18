package main.javafx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PopUp {
    
    Button closeButton;
    public PopUp(String text){
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Règles du jeu");
        VBox popupVBox = new VBox(10);

        Label textArea = new Label(text);
        textArea.setWrapText(true);

        closeButton = new Button("Fermer");
        closeButton.setOnAction(e -> popupStage.close());
        popupVBox.setSpacing(50);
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
