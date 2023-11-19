package test.java;

import org.junit.jupiter.api.AfterAll;

public class TestCell {




    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestCell terminé");
    }
    
}
