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

public class TestCoordinate {

    Coordinate c1;
    Coordinate c2;
    Coordinate c3;
    Coordinate c4;

    @BeforeEach
    public void setUp() {
        c1 = new Coordinate(1,1);
        c2 = new Coordinate(5,5);
        c3 = new Coordinate(3,4);
        c4 = new Coordinate(-1,-1);
    }

    @Test
    public void testGetRow() {
        assertEquals(1, c1.getRow());
        assertEquals(5, c2.getRow());
        assertEquals(3, c3.getRow());
        assertEquals(-1, c4.getRow());
        assertNotEquals(2, c1.getRow());
        assertNotEquals(6, c2.getRow());
        assertNotEquals(4, c3.getRow());
        assertNotEquals(0, c4.getRow());
    }

    @Test
    public void testGetCol() {
        assertEquals(1, c1.getCol());
        assertEquals(5, c2.getCol());
        assertEquals(4, c3.getCol());
        assertEquals(-1, c4.getCol());
        assertNotEquals(2, c1.getCol());
        assertNotEquals(6, c2.getCol());
        assertNotEquals(3, c3.getCol());
        assertNotEquals(0, c4.getCol());
    }

    @Test
    public void testGetXY() {
        assertEquals("1/1", c1.getXY());
        assertEquals("5/5", c2.getXY());
        assertEquals("3/4", c3.getXY());
        assertEquals("-1/-1", c4.getXY());
        assertNotEquals("2/1", c1.getXY());
        assertNotEquals("5/6", c2.getXY());
        assertNotEquals("4/3", c3.getXY());
        assertNotEquals("0/0", c4.getXY());
    }

    @Test
    public void testIsValid() {
        assertTrue(c1.isValid());
        assertTrue(c2.isValid());
        assertTrue(c3.isValid());
        assertFalse(c4.isValid());
        //assertThrows(IndexOutOfBoundsException.class, c4::isValid);
    }

    @Test
    public void testToString(){
        assertEquals("Coordinate : 1/1 | X = 1 | Y = 1", c1.toString());
        assertEquals("Coordinate : 5/5 | X = 5 | Y = 5", c2.toString());
        assertEquals("Coordinate : 3/4 | X = 3 | Y = 4", c3.toString());
        assertEquals("INVALID Coordinate : -1/-1 | X = -1 | Y = -1", c4.toString());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestCoordinate terminé");
    }
    
}