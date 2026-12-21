/**
 * Placement - creates a receipt for a word placement on a grid which includes the information
 * of the word itself, the row, column, direction in which it was placed, and an indication of 
 * if a cell was "just filled"
 *
 * @author Mia Jacobson 10/12/26
 */

public class Placement{
    private final String word;
    private final int row;
    private final int col;
    private final boolean horizontal;
    private final boolean[] justFilled;

//constructor
public Placement(String word, int row, int col, boolean horizontal, boolean[] justFilled){
    this.word = word;
    this.row = row;
    this.col = col;
    this.horizontal = horizontal;
    this.justFilled = justFilled; // store the boolean array indicating which letters were just filled for use in removal method
}

//getters
public String getWord(){
    return word;
}

public int getRow(){
    return row;
}

public int getCol(){
    return col;
}

public boolean isHorizontal(){
    return horizontal;
}

public boolean[] getJustFilled(){
    return justFilled;
}

}
