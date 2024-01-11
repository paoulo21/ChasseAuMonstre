package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;

import main.java.Board;
import main.java.Coordinate;

public class TestBoard {

    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board();
    }

    @Test
    public void testBoardInitialization() {
        board = new Board(5, 5, 2, 2, 4, 4, 20);
        assertNotNull(board);
        assertEquals(5, board.getwidth());
        assertEquals(5, board.getheight());
        assertNotNull(board.getMonster());
        assertNotNull(board.getExitCoordinate());
    }

    @Test
    public void testSetMonsterExit() {
        board = new Board(5, 5, 2, 2, 4, 4, 20);
        Coordinate monster = new Coordinate(1, 1);
        Coordinate exit = new Coordinate(3, 3);
        board.setMonsterExit(monster.getRow(), monster.getCol(), exit.getRow(), exit.getCol());
        assertEquals('M', board.getgrid().get(monster).getName());
        assertEquals('X', board.getgrid().get(exit).getName());
    }

    /**
     * Permet de confimer que tout les tests ont été effectué et réussi
     * @see org.junit.jupiter.api.AfterAll
     */
    @AfterAll
    public static void tearDown() {
        System.out.println("TestBoard terminé");
    }

}
