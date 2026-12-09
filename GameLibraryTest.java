import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 * The test class GameLibraryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameLibraryTest
{
    /**
     * Default constructor for test class GameLibraryTest
     */
    public GameLibraryTest()
    {
        //constructor
    }
    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
        new Game("HK", 12, 10, "PC and Console");
        new Game("Cuphead", 10, 8, "PC and Console");
        new Game("Grow A Garden", 2, 0, "PC");
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
    @Test
    public void testGamesAdded(){
        assertEquals(3, GameLibrary.top.size());
        assertTrue(GameLibrary.top.containsKey("HK"));
        assertTrue(GameLibrary.top.containsKey("Cuphead"));
        assertTrue(GameLibrary.top.containsKey("Grow A Garden"));
    }
    @Test
    public void testTopGames(){
        GameLibrary.topGames();
        assertEquals(3, GameLibrary.top.size());
    }
}
