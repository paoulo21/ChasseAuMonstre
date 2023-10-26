package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Hunter;

public class TestHunter {

    Hunter h1;
    Hunter h2;
    Hunter h3;
    Hunter h4;

    @BeforeEach
    public void setUp() {
        h1 = new Hunter("Hocine");
        h2 = new Hunter("Manel");
        h3 = new Hunter();
        h4 = new Hunter("Hocine");
    }






    @AfterAll
    public static void testFin() {
        System.out.println("TestPlayer terminé");
    }
}
