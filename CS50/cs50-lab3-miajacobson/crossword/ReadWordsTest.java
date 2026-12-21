import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * @author Mia Jacobson 10/12/26
 * CS50 Fall Professor Kotz
 */

public class ReadWordsTest {

@Test
void nonLettersAreRejected() {
    assertThrows(IllegalArgumentException.class, () -> ReadWords.parse("HELLO H77"));
    }

@Test
void singleLetterIsRejected(){
    assertThrows(IllegalArgumentException.class, () -> ReadWords.parse("HELLO H"));
    }

@Test
void blankFileGivesEmptyWordList(){
    assertEquals(List.of(), ReadWords.parse(""));
}

@Test
void missingFileThrowsIOException(){
    assertThrows(java.io.IOException.class, () -> ReadWords.scan("random.txt"));
}

@Test
void wordsAreMadeUpperCase(){
    assertEquals(List.of ("HELLO", "WORLD"), ReadWords.parse("hello world"));
}

@Test // to account for varoius wordfile arrangements
void spacesAndNewLinesBetweenWordsAreAccepted(){
    assertEquals(List.of("HELLO", "WORLD"), ReadWords.parse("\t   hello\n     world"));
}

}