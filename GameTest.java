import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class GameTest
{
    public GameTest()
    {
        //constructor
    }
    @BeforeEach
    public void setUp()
    {
        new Game("HK", 12, 10, "PC and Console");
    }
    @AfterEach
    public void tearDown()
    {
    }
    @Test
    public void printDetailsTest(){
        Game.printDetails();
    }
    @Test
    public void gameRunTest(){
        Game.gameRun();
    }
}