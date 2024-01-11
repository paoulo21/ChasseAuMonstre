package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.CellEvent;
import main.java.Coordinate;

public class TestCellEvent {

    @Test
    public void testGetTurn() {
        ICoordinate coordinate = new Coordinate(1, 2);
        CellInfo cellinfo = CellInfo.EMPTY;
        int turn = 5;

        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, cellinfo, turn);
        assertEquals(turn, cellEvent.getTurn());
    }

    @Test
    public void testGetState() {
        ICoordinate coordinate = new Coordinate(1, 2);
        CellInfo cellinfo = CellInfo.WALL;

        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, cellinfo);
        assertEquals(cellinfo, cellEvent.getState());
    }

    @Test
    public void testGetCoord() {
        ICoordinate coordinate = new Coordinate(3, 4);
        CellInfo cellinfo = CellInfo.MONSTER;

        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, cellinfo);
        assertEquals(coordinate, cellEvent.getCoord());
    }

    @Test
    public void testIsMonster() {
        ICoordinate coordinate = new Coordinate(1, 1);
        CellInfo cellinfo = CellInfo.MONSTER;

        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, cellinfo);
        assertTrue(cellEvent.isMonster());
    }

    @Test
    public void testToString() {
        ICoordinate coordinate = new Coordinate(2, 2);
        CellInfo cellinfo = CellInfo.EXIT;

        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, cellinfo);
        assertEquals("EXIT", cellEvent.toString());
        assertNotEquals("EMPTY", cellEvent.toString());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestCellEvent terminé");
    }
}
