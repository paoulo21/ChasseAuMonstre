package test.java;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;

import main.java.Cell;

public class TestCell {

    Cell c1;
    Cell c2;
    Cell c3;
    Cell c4;
    Cell c5;

    @BeforeEach
    public void setUp(){
        this.c1 = new Cell('M', null);
        this.c2 = new Cell('H', null);
        this.c3 = new Cell(' ', null);
        this.c4 = new Cell('M', null);
        this.c5 = new Cell(' ', null);
    }




    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestCell terminé");
    }
    
}
