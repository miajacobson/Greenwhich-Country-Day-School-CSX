import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @author Mia Jacobson 10/12/26
 * CS50 Fall Professor Kotz
 */

public class GridTest {

    private Grid blank;

    @BeforeEach // sets up a blank 9 x 6 grid before each test
    void setUp() {
    blank = new Grid (9,6);
    }

    @Test
    void widthZeroRejected(){
        assertThrows(IllegalArgumentException.class, () -> { new Grid(0, 5); });
    }

    @Test
    void heightZeroRejected(){
        assertThrows(IllegalArgumentException.class, () -> { new Grid(5, 0); });
    }

    @Test 
    void everyWordIntersectsAnotherWord(){ 
        blank.place("HELLO", 0, 0, true);
        assertFalse(blank.canPlace("WORLD", 4, 4, true));
    }

    @Test // makes sure first word is allowed to be placed without a false intersection flag
    void firstWordIsAllowedToNotIntersect(){
        assertTrue(blank.canPlace("HELLO", 0, 0, true));
    }

    @Test
    void mismatchedLetterAtCrossingIsRejected(){
        blank.place("HELLO", 0, 0, true);
        assertFalse(blank.canPlace("WORLD", 0, 0, false));
    }

    @Test // makes sure works can't touch in more than one place
    void adjacentWordsAreRejected(){ 
        blank.place("HELLO", 0, 0, true);
        blank.place("LOW", 0, 2, false);
        assertFalse(blank.canPlace("ONION", 1, 2, true));
    }

    @Test
    void wordOneLetterTooLongForWidthIsRejected(){
        assertFalse(blank.canPlace("FRIENDSHIP", 0, 0, true));
    }

    @Test
    void wordOneLetterTooLongForHeightIsRejected(){
        assertFalse(blank.canPlace("BECAUSE", 0, 0, false));
    }

    @Test // makes sure word can't overlap itself 
    void sameWordInSameDirectionIsRejected(){
        blank.place("HELLO", 0, 0, true);
        assertFalse(blank.canPlace("HELLO", 0, 0, true));
    }

    @Test
    void removingOnlyWordRevertsGridToEmpty(){
        Placement hello = blank.place("HELLO", 0, 0, true);
        blank.remove(hello);
        assertTrue(blank.canPlace("WORD", 1, 3, true));

    }

    @Test
    void removingCrossedWordKeepsSharedLetter(){
        blank.place("HELLO", 0, 0, true);
        Placement low = blank.place ("LOW", 0, 2, false);
        blank.remove(low);
        assertTrue(blank.canPlace("LOW", 0, 2, false));
    }

}





