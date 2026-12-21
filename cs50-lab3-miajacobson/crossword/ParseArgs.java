import java.io.IOException;
import java.util.List;

/**
 * ParseArgs - parses user inputs to discinguish between file, width, and height inputs
 * and catch input errors before they get further into the grid placing process
 *
 * @author Mia Jacobson 10/12/26
 */

public class ParseArgs{

private final String filename;
private final int widthInput;
private final int heightInput;
private final List<String> wordList;

//constructor
public ParseArgs(String filename, int widthInput, int heightInput, List<String> wordList){
    this.widthInput = widthInput;
    this.heightInput = heightInput;
    this.filename = filename;
    this.wordList = wordList;
}

//getters
public String getfilename(){
    return filename;
}

public int getwidthInput(){
    return widthInput;
}

public int getheightInput(){
    return heightInput;
}

public List<String> getwordList(){
    return wordList;
}

/**
 * Reads command line arguments, checks for any exceptions, and creates a new ParseArgs object
 * @param args command line arguments (filename, width, height)

 * @return  new ParseArgs object containing parsed/labelled arguments and a list of words within the file
 * @throws IllegalArgumentException if incorrect amount of inputs, if filenname doesn't exist
 * or if the file contains invalid words               
 */

public static ParseArgs parse(String[] args)throws IOException{//make sure correct number of args
    if (args.length !=3){
        throw new IllegalArgumentException ("please provide filename, width, and height");
    }

String filename = args[0];
 //labelling inputs for use in helper 
int widthInput = parseSize("width",args[1]); 
int heightInput = parseSize("height", args[2]);

List<String>wordList;
try{
    wordList = ReadWords.scan(filename);
}
catch(IllegalArgumentException e){
    throw new IllegalArgumentException(filename + ": " + e.getMessage());
}
catch(IOException e){
    throw new IllegalArgumentException(filename + ": could not be read.");
} 
return new ParseArgs(filename, widthInput, heightInput, wordList);
}

/**
 * Helper method to catch invalid width and height user inputs
 * @param name label of width or height
 * @param value user input for w/h

 * @return  value of input    
 * @throws IllegalArgumentException if value is less than 1 or an non-integer symbol
 */

private static int parseSize(String name, String value){
    
    try{
        int size = Integer.parseInt(value);
        if (size < 1){
            throw new IllegalArgumentException(name + " must be positive");
        }
        return size;
    }
    catch(NumberFormatException e){
        throw new IllegalArgumentException(name + " must be an integer");
    }

}
}
