import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * ReadWords - Checks to make sure each word in the list is valid
 *
 * @author Mia Jacobson 10/12/26
 */

public class ReadWords{

/**
 * Parses each word in the list and checks if it is valid
 * @param text contents of the file

 * @return  wordList: a list of valid words in uppercase
 * @throws IllegalArgumentException if word is not a letter or not 2 or more letters
 */

public static List<String> parse (String text){
    List<String> wordList = new ArrayList<>();
    for (String word : text.trim().split("\\s+")){
        if (word.isEmpty()){// if whole file is blank
            continue;
        }
        if (!word.matches("[A-Za-z]{2,}")){
            throw new IllegalArgumentException("invalid word: " + word);
        }
        wordList.add(word.toUpperCase());

    }

    return wordList;
    }

/**
 * Calls parse function on a file
 * @param filename file given in command line argument

 * @return wordList: a list of valid words in uppercase
* @throws IOException  if file can't be found

 */

public static List<String> scan (String filename) throws IOException{
    return parse(Files.readString(Path.of(filename)));   
}
}
