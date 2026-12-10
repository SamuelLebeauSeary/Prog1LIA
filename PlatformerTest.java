

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlatformerTest
{
    public PlatformerTest()
    {
        
    }
    @BeforeEach
    public void setUp()
    {
        new Platformer("HK", 12, 50, 10, "PC and Console");
    }
    @AfterEach
    public void tearDown()
    {
        
    }
    @Test
    public void testPrintDetails(){
        Platformer.printDetails();
    }
}