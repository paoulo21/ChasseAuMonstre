package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import fr.univlille.iutinfo.cam.player.perception.ICoordinate;
import main.java.Cell;
import main.java.CellEvent;
import main.java.Coordinate;

public class TestCell {

    @Test
    public void testCellCreation() {
        ICoordinate coordinate = new Coordinate(0, 0);
        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, CellInfo.MONSTER);
        Cell cell = new Cell('M', cellEvent);

        // Vérification des valeurs initiales
        assertEquals('M', cell.getName());
        assertEquals(coordinate, cell.getCoordinate());
        assertEquals(CellInfo.MONSTER, cell.getInfoCell());
        assertEquals(0, cell.getTurn());
        assertFalse(cell.isShot());
        assertTrue(cell.isMonster());
        assertFalse(cell.isWall());
        assertFalse(cell.isEmpty());
        assertFalse(cell.isExit());
    }

    @Test
    public void testCellMethods() {
        // Création d'une cellule avec un événement fictif
        ICoordinate coordinate = new Coordinate(1, 2);
        CellEvent cellEvent = new CellEvent((Coordinate) coordinate, CellInfo.EXIT);
        Cell cell = new Cell('D', cellEvent);

        // Modification de la cellule
        cell.setInfoCell(CellInfo.EMPTY);
        cell.setTurn(3);
        cell.setName('E');

        // Vérification des modifications
        assertEquals('E', cell.getName());
        assertEquals(coordinate, cell.getCoordinate());
        assertEquals(CellInfo.EMPTY, cell.getInfoCell());
        assertEquals(3, cell.getTurn());
        assertTrue(cell.isShot());
        assertFalse(cell.isMonster());
        assertFalse(cell.isWall());
        assertTrue(cell.isEmpty());
        assertFalse(cell.isExit());
    }

    @Test
    public void testCellToString() {
        ICoordinate coordinate = new Coordinate(3, 4);
        CellEvent cellEvent = new CellEvent((Coordinate)coordinate, CellInfo.WALL);
        Cell cell = new Cell('W', cellEvent);
        assertEquals("WALL", cell.toString());
        assertNotEquals("MONSTER", cell.toString());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestCell terminé");
    }
}