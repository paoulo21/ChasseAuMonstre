package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.actors.Player;

public class TestPlayer {

    private Player p1;
    private Player p2;
    private Player p3;
    private Player p1bis;

    @BeforeEach
    public void setUp() {
        p1 = new Player("Hocine");
        p2 = new Player("Manel");
        p3 = new Player();
        p1bis = new Player("Hocine");
    }

    @Test
    public void testGetName() {
        assertEquals("Hocine", p1.getName());
        assertEquals("Manel", p2.getName());
        assertEquals("Invité", p3.getName());
        assertEquals("Hocine", p1bis.getName());
        assertNotEquals("Invité",p1.getName());
        assertNotEquals("Invité",p2.getName());
        assertNotEquals("Hocine",p3.getName());
        assertNotEquals("Manel",p1.getName());
        assertNotEquals("Ilies",p2.getName());
        assertNotEquals("Paul-Louis",p3.getName());
    }

    @Test
    public void rename(){
        assertFalse(p1.rename(p2.getName()));
        assertTrue(p1.rename(p1bis.getName()));
    }

    @Test
    public void testSetName(){
        p1.setName("Player1");
        p2.setName("Player2");
        p3.setName("Player3");
        p1bis.setName("Player5");
        assertEquals("Player1", p1.getName());
        assertEquals("Player2", p2.getName());
        assertEquals("Player3", p3.getName());
        assertEquals("Player5", p1bis.getName());
        assertNotEquals("Hocine",p1.getName());
        assertNotEquals("Manel",p2.getName());
        assertNotEquals("Ilies",p3.getName());
        assertNotEquals("Hocine",p1bis.getName());
    }

    @Test
    public void testToString(){
        assertEquals("Hocine", p1.toString());
        assertEquals("Manel", p2.toString());
        assertEquals("Invité", p3.toString());
        assertNotEquals("Invité",p1.toString());
        assertNotEquals("Invité",p2.toString());
        assertNotEquals("Ilies",p3.toString());
        assertNotEquals("Manel",p1.toString());
        assertNotEquals("Ilies",p2.toString());
        assertNotEquals("Paul-Louis",p3.toString());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestPlayer terminé");
    }
}