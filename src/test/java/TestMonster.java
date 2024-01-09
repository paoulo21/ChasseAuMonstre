package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Coordinate;
import main.java.actors.Monster;

public class TestMonster {
    
    Monster m1;
    Monster m2;
    Monster m3;

    @BeforeEach
    public void setUp(){
        this.m1 = new Monster("Manel");
        this.m2 = new Monster("Hocine");
        this.m3 = new Monster();
    }

    @Test
    void testAddCoordinate() {
        Coordinate coordinate = new Coordinate(1, 1);
        m1.addCoordinate(coordinate);
        assertEquals(1, m1.size());
        assertTrue(m1.getMonsterList().contains(coordinate));
    }

    @Test
    public void testToString() {
        assertEquals("Manel the Monster", m1.toString());
        assertEquals("Hocine the Monster", m2.toString());
        assertEquals("Invité the Monster", m3.toString());
        assertNotEquals("Hocine the Hunter", m1.toString());
        assertNotEquals("Manel the Hunter", m2.toString());
        assertNotEquals("Invité the Hunter", m3.toString());
        assertNotEquals("Hocine", m2.toString());
        assertNotEquals("Invité", m3.toString());
    }

    @Test
    public void testResetMonster(){
        m1.addCoordinate(new Coordinate(1,1));
        m1.addCoordinate(new Coordinate(1,2));
        m2.addCoordinate(new Coordinate(2,2));
        m3.addCoordinate(new Coordinate(3,3));
        m1.resetMonster();
        m2.resetMonster();
        assertEquals(0, m1.getMonsterList().size());
        assertEquals(0, m2.getMonsterList().size());
        assertEquals(1, m3.getMonsterList().size());
    }

    @Test
    void testIsPass() {
        Coordinate coordinate = new Coordinate(3, 3);
        assertFalse(m1.isPass(coordinate));
        m1.addCoordinate(coordinate);
        assertTrue(m1.isPass(coordinate));
    }

    @Test
    void testGetTurnPassed() {
        Coordinate coordinate = new Coordinate(5, 5);
        m1.addCoordinate(coordinate);
        assertEquals(0, m1.getTurnPassed(coordinate));
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestMonster terminé");
    }
}
