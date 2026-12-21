import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * @author Mia Jacobson 10/12/26
 * CS50 Fall Professor Kotz
 */

public class ParseArgsTest {

@Test
void tooFewArgsThrowsIllegalArgumentException(){
    assertThrows(IllegalArgumentException.class, () -> ParseArgs.parse(new String[]{"words.txt", "6"}));
}


@Test
void tooManyArgsThrowsIllegalArgumentException(){
    assertThrows(IllegalArgumentException.class, () -> ParseArgs.parse(new String[]{"words.txt", "6", "9", "5"}));
}


@Test
void noArgsThrowsIllegalArgumentException(){
    assertThrows(IllegalArgumentException.class, () -> ParseArgs.parse(new String[]{}));
}


@Test
void invalidArgThrowsIllegalArgumentException(){
    assertThrows(IllegalArgumentException.class, () -> ParseArgs.parse(new String[]{"words.txt", "6", "a"}));
}




}