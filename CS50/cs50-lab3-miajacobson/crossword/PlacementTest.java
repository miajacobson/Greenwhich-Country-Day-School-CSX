import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @author Mia Jacobson 10/12/26
 * CS50 Fall Professor Kotz
 */

public class PlacementTest {
    
Placement placement;

@BeforeEach
void setUp(){
    boolean[]wasFilled = {false, true, true, true};
    placement = new Placement("HINT", 1, 2, true, wasFilled);
}

@Test // tests getters
void returnsConstructorCorrectly(){
    assertEquals("HINT", placement.getWord());
    assertEquals(1, placement.getRow());
    assertEquals(2, placement.getCol());
    assertTrue(placement.isHorizontal());
}

@Test
void justFilledArrayMatchesArrayPassedIn(){
   assertArrayEquals(new boolean[]{false, true, true, true}, placement.getJustFilled());
}

}





