//Every comment is a note for you, Benjamin. 
//Don't forget to delete them once you're done.
//Use GameTest as an example

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class RpgTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RpgTest
{
    public RpgTest()
    {
    }
    @BeforeEach
    public void setUp()
    {
        new Rpg("HK", 12, 150, 10, "PC and Console");    
    }
    @AfterEach
    public void tearDown()
    {
    }
    @Test
    public void testPrintDetails(){
        Rpg.printDetails();
    }
}