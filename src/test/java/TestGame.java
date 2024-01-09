package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



import main.java.Coordinate;
import main.java.Game;
import main.java.actors.Hunter;
import main.java.actors.Monster;

public class TestGame {
    Game g1;
    Game g2;
    Game g3;
    Game g4;
    Monster m;
    Hunter h;

    @BeforeEach
    public void setUp() {
        m = new Monster("Monster");
        h = new Hunter("Hunter");
        g1 = new Game(5, 4, m, h);
        g2 = new Game(m, h);
        g3 = new Game(6);
        g4 = new Game();
    }

    @Test
    public void testGame(){
        assertNotNull(g1);
        assertNotNull(g2);
        assertNotNull(g3);
        assertNotNull(g4);
    }

    @Test
    public void testGetMonster(){
        assertEquals(m, g1.getMonster());
        assertEquals(m, g2.getMonster());
        assertNotEquals(m, g3.getMonster());
        assertNotEquals(m, g4.getMonster());
    }

    @Test
    public void testgetSizeX(){
        assertEquals(5, g1.getSizeX());
        assertEquals(10, g2.getSizeX());
        assertEquals(6, g3.getSizeX());
        assertEquals(10, g4.getSizeX());
    }

    @Test
    public void testgetSizeY(){
        assertEquals(4, g1.getSizeY());
        assertEquals(10, g2.getSizeY());
        assertEquals(6, g3.getSizeY());
        assertEquals(10, g4.getSizeY());
    }
    
    @Test
    public void testGetHunter(){
        assertEquals(h, g1.getHunter());
        assertEquals(h, g2.getHunter());
        assertNotEquals(h, g3.getHunter());
        assertNotEquals(h, g4.getHunter());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestGame terminé");
    }
}
