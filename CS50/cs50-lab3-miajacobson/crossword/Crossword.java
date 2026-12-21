import java.io.IOException;
import java.util.List;

/**
 * Crossword - uses a backtracking method to print a crossword-like arrangement of given 
 * words inside given dimensions.
 *
 * usage: java Crossword.java [filename] [width] [height]
 *
 * @author Mia Jacobson 10/12/26
 */

public class Crossword{
    
   public static void main(String[] args) {
    try {
        ParseArgs parseArgs = ParseArgs.parse(args);
        if (parseArgs.getwordList().isEmpty()){ 
            System.exit(0);
        }

        Grid grid = new Grid (parseArgs.getwidthInput(), parseArgs.getheightInput());
        if (solve(parseArgs.getwordList(), 0, grid)==true){
            grid.print();
            System.exit(0);
        }
        else{
            System.out.println("No solution fits in a " + parseArgs.getwidthInput() + "x" + parseArgs.getheightInput() + " grid.");
            System.exit(1);
        }
    }

    catch (IllegalArgumentException | IOException e) {
        System.err.println(e.getMessage());
        System.exit(1);
    }
}

/**
 * Backtracking method; multiple nested loops through grid to see if word is placeable
 * @param words  List of words given in argument
 * @param index  Position of word in list
 * @param grid   Local instance of grid

 * @return       boolean if given words, height, and width are solvable
 */

static boolean solve(List<String> words, int index, Grid grid){ //backtracking method
    if(index == words.size()){
        return true;
    }
    for(int i=0; i<grid.getHeight(); i++){
        for (int j=0; j<grid.getWidth(); j++){
            for (boolean horizontal : new boolean[]{true, false}) {
            if (grid.canPlace(words.get(index), i, j, horizontal)){
                Placement placement = (grid.place(words.get(index),i,j, horizontal));
                if(solve(words, index + 1, grid)){
                    return true;
                }
                else{
                    grid.remove(placement);
                }

            }

            }

        }
    }
    return false;

}
}
