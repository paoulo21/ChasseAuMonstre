package main.javafx;

import java.util.Scanner;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import main.java.Cell;

public class Plateau extends Application{
    int sizeTab;
    Cell[][] tableauCell;

public void start(Stage stage) {
  GridPane grid = new GridPane();
    Scanner sc = new Scanner(System.in);
    System.out.println("Saisissez la taille du plateau : ");
    sizeTab = sc.nextInt();
    tableauCell = new Cell[sizeTab + 1][sizeTab + 1];
 
    for (int row = 0; row < (sizeTab + 1); row++) {
        for (int col = 0; col < (sizeTab + 1); col++) {
            tableauCell[row][col] = new Cell();
            if (col == 0 && row != sizeTab) {
                
                textDisplay(grid, Integer.toString(row+1), row , col);
            } else if (row != sizeTab) {
                
                Rectangle rec = new Rectangle();

                rec.setOnMouseEntered( e -> {rec.setFill(Color.RED);});
                rec.setOnMouseExited( e -> {rec.setFill(Color.WHITE);});

                rec.setWidth(50);
                rec.setHeight(50);
                
                rec.setStroke(Color.BLACK);
                rec.setFill(Color.WHITE);

                GridPane.setRowIndex(rec, row);
                GridPane.setColumnIndex(rec, col);
                grid.getChildren().addAll(rec);
            }
        }
        System.out.println("-----------------------------------");
        if (row == sizeTab) {
            
            for (int col = 1; col < (sizeTab + 1); col++) {
                if (col == 0) {
                    textDisplay(grid, "", row, col);
                } else {
                    textDisplay(grid, Integer.toString(col), row, col);
                }
            }
        }  
}
 
    Scene scene = new Scene(grid, (sizeTab+1)*70, (sizeTab+1)*60);
 
    stage.setTitle("Grid");
    stage.setScene(scene);
 
    stage.show();
 
}
 
private void textDisplay(GridPane grid, String theText, int row, int col) {
    Text text = new Text();
    text.setWrappingWidth(50);
    text.setText(theText);
    text.setTextAlignment(TextAlignment.CENTER);
    GridPane.setRowIndex(text, row);
    GridPane.setColumnIndex(text, col);
    grid.getChildren().addAll(text);
}
    public static void main(String[] args) {
        Application.launch(args);
    }



}





/*private Cell[][] grille;
    private static final int DEFAUT_X = 10;
    private static final int DEFAUT_Y = 10;


    public Plateau(int x, int y){
        this.grille = new Cell[x][y];
    }
    public Plateau(){
        this(DEFAUT_X,DEFAUT_Y);
    }

    public void creationPlateau(){
        for (int i = 0; i < this.grille[0].length; i++) {
            for (int j = 0; j < this.grille[1].length; j++) {
                this.grille[i][j] = new Cell();
            }
        }
    }

    public void dessin(Graphics gc){
        
    }*/