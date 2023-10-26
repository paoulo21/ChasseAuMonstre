package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Player;

public class TestPlayer {

    private Player p1;
    private Player p2;
    private Player p3;
    private Player p4;
    private Player p5;
    private Player p1bis;

    @BeforeEach
    public void setUp() {
        p1 = new Player("Hocine");
        p2 = new Player("Manel");
        p3 = new Player("Ilies");
        p4 = new Player("Paul-Louis");
        p5 = new Player();
        p1bis = new Player("Hocine");
    }

    @Test
    public void testGetName() {
        assertEquals("Hocine", p1.getName());
        assertEquals("Manel", p2.getName());
        assertEquals("Ilies", p3.getName());
        assertEquals("Paul-Louis", p4.getName());
        assertEquals("Invité", p5.getName());
        assertEquals("Hocine", p1bis.getName());
        assertNotEquals("Invité",p1.getName());
        assertNotEquals("Invité",p2.getName());
        assertNotEquals("Invité",p3.getName());
        assertNotEquals("Invité",p4.getName());
        assertNotEquals("Manel",p1.getName());
        assertNotEquals("Ilies",p2.getName());
        assertNotEquals("Paul-Louis",p3.getName());
        assertNotEquals("Hocine",p4.getName());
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
        p4.setName("Player4");
        p5.setName("Player5");
        p1bis.setName("Player6");
        assertEquals("Player1", p1.getName());
        assertEquals("Player2", p2.getName());
        assertEquals("Player3", p3.getName());
        assertEquals("Player4", p4.getName());
        assertEquals("Player5", p5.getName());
        assertEquals("Player6", p1bis.getName());
        assertNotEquals("Hocine",p1.getName());
        assertNotEquals("Manel",p2.getName());
        assertNotEquals("Ilies",p3.getName());
        assertNotEquals("Paul-Louis",p4.getName());
        assertNotEquals("Invité",p5.getName());
        assertNotEquals("Hocine",p1bis.getName());
    }

    @Test
    public void testToString(){
        assertEquals("Hocine", p1.toString());
        assertEquals("Manel", p2.toString());
        assertEquals("Ilies", p3.toString());
        assertEquals("Paul-Louis", p4.toString());
        assertEquals("Invité", p5.toString());
        assertNotEquals("Invité",p1.toString());
        assertNotEquals("Invité",p2.toString());
        assertNotEquals("Invité",p3.toString());
        assertNotEquals("Invité",p4.toString());
        assertNotEquals("Manel",p1.toString());
        assertNotEquals("Ilies",p2.toString());
        assertNotEquals("Paul-Louis",p3.toString());
        assertNotEquals("Hocine",p4.toString());
    }

    @AfterAll
    public static void tearDown() {
        System.out.println("TestPlayer terminé");
    }
    
}
