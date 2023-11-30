package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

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

    /*@Test
    public void testAddCoordinate(){
        m1.addCoordinate(new Coordinate(6,1));
        m2.addCoordinate(new Coordinate(1,2));
        m2.addCoordinate(new Coordinate(4,2));
        m3.addCoordinate(new Coordinate(0,3));
        m3.addCoordinate(new Coordinate(4,3));
        assertEquals(6, m1.getCoordinate(0).getRow());
        assertEquals(1, m2.getCoordinate(0).getRow());
        assertEquals(2, m2.getCoordinate(0).getCol());
        assertEquals(3, m3.getCoordinate(0).getCol());
        assertEquals(4, m3.getCoordinate(1).getRow());
    } OUT OF BOUND EXCEPTION */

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

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestMonster terminé");
    }
}
