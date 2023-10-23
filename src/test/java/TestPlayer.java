package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
    public void testAlreadyTake(){
        assertTrue(p1.alreadyTake(p1bis.getName()));
        assertTrue(p1bis.alreadyTake(p1.getName()));
        assertFalse(p1.alreadyTake(p2.getName()));
        assertFalse(p1bis.alreadyTake(p2.getName()));
        assertFalse(p1.alreadyTake(p3.getName()));
        assertFalse(p1bis.alreadyTake(p3.getName()));
        assertFalse(p1.alreadyTake(p4.getName()));
        assertFalse(p1bis.alreadyTake(p4.getName()));
        assertFalse(p1.alreadyTake(p5.getName()));
        assertFalse(p1bis.alreadyTake(p5.getName()));
        assertFalse(p2.alreadyTake(p1.getName()));
        assertFalse(p2.alreadyTake(p1bis.getName()));
        assertFalse(p2.alreadyTake(p3.getName()));
        assertFalse(p2.alreadyTake(p4.getName()));
        assertFalse(p2.alreadyTake(p5.getName()));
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
    
}
