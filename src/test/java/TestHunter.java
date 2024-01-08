package test.java;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Coordinate;
import main.java.actors.Hunter;

public class TestHunter {

    Hunter h1;
    Hunter h2;
    Hunter h3;


    @BeforeEach
    public void setUp() {
        h1 = new Hunter("Hocine");
        h2 = new Hunter("Manel");
        h3 = new Hunter();
    }

    /**
     * Permets de tester la méthode addCoordinate
     * @see Hunter#addCoordinate(Coordinate)
     * @see Coordinate#isValid()
     * @throws IllegalArgumentException si la coordonnée n'est pas valide
     */
    @Test
    public void testAddCoordinate(){
        assertTrue(h1.addCoordinate(new Coordinate(1,1)));
        assertThrows(IllegalArgumentException.class, () -> h1.addCoordinate(new Coordinate(-1,-1)));
        assertTrue(h2.addCoordinate(new Coordinate(1,2)));
        assertThrows(IllegalArgumentException.class, () -> h2.addCoordinate(new Coordinate(-1,2)));
        assertTrue(h3.addCoordinate(new Coordinate(3,1)));
        assertThrows(IllegalArgumentException.class, () -> h3.addCoordinate(new Coordinate(3,-1)));
    }

    /**
     * Permets de tester la méthode toString
     * @see Hunter#toString()
     */
    @Test
    public void testToString() {
        assertEquals("Hocine the Hunter", h1.toString());
        assertEquals("Manel the Hunter", h2.toString());
        assertEquals("Invité the Hunter", h3.toString());
        assertNotEquals("Hocine the Monster", h1.toString());
        assertNotEquals("Manel the Monster", h2.toString());
        assertNotEquals("Invité the Monster", h3.toString());
        assertNotEquals("Hocine", h2.toString());
        assertNotEquals("Invité", h3.toString());
    }

    /**
     * Permets de tester la méthode getHunter
     * @see Hunter#getHunter()
     * @see Hunter#addCoordinate(Coordinate)
     * @see Hunter#resetHunter()
     */
    @Test
    public void testResetHunter(){
        h1.addCoordinate(new Coordinate(1,1));
        h1.addCoordinate(new Coordinate(1,2));
        h2.addCoordinate(new Coordinate(2,2));
        h3.addCoordinate(new Coordinate(3,3));
        h1.resetHunter();
        h2.resetHunter();
        assertEquals(0, h1.getHunter().size());
        assertEquals(0, h2.getHunter().size());
        assertEquals(1, h3.getHunter().size());
        assertNotEquals(1, h1);
        assertNotEquals(-1, h2);
        assertNotEquals(0, h3);
    }

    @Test
    void testGetCoordinate() {
        Coordinate coordinate1 = new Coordinate(1, 1);
        Coordinate coordinate2 = new Coordinate(2, 2);
        h1.addCoordinate(coordinate1);
        h1.addCoordinate(coordinate2);
        assertEquals(coordinate1, h1.getCoordinate(0));
        assertEquals(coordinate2, h1.getCoordinate(1));
        assertEquals(coordinate2, h1.getCoordinate(2));
    }

    @Test
    void testGetLastShoot() {
        Coordinate coordinate = new Coordinate(3, 3);
        assertNull(h1.getLastShoot());
        h1.addCoordinate(coordinate);
        assertEquals(coordinate, h1.getLastShoot());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestHunter terminé");
    }
}
