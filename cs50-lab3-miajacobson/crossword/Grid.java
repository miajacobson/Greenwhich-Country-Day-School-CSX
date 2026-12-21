import java.util.Arrays;

/**
 * Grid - a 2d array and its rules for word placement
 *
 * @author Mia Jacobson 10/12/26
 */

public class Grid{
    private int wordCount;
    private final char[][] map;
    private final int width;
    private final int height;
    private final boolean horizontal [][];
    private final boolean vertical [][];

//constructor
public Grid(int width, int height){
    this.map = new char[height][width];
    this.horizontal = new boolean[height][width];
    this.vertical = new boolean[height][width];
    this.width = width;
    this.height = height;

    if (width <= 0 || height <= 0) { //first catch if h/w are illegal before anything else is carried out
    throw new IllegalArgumentException("width and height must be positive");
    }

    for(int r=0; r<height; r++){ //adding dots to create an empty array
        Arrays.fill(this.map[r], '.');

    }
}

//getters
public int getWidth(){
    return width;
}

public int getHeight(){
    return height;
}

/**
 * Prints grid to standart output
 * @return void
 */

public void print(){
    for(int r=0; r<height; r++){
        System.out.println(new String(map[r]));
    }
}

/**
 * Creates a record or "receipt" of placement of a word for later use if need to delete
 * @param word  word to be placed
 * @param row  row number
 * @param col  col number
 * @param horizontal  true if word is placed horizontal, false for vertical

 * @return       placement receipt of a word that was placed
 */

public Placement place (String word, int row, int col, boolean horizontal){
    boolean[] justFilled = new boolean[word.length()];
    for(int i=0; i<word.length(); i++){
        if(horizontal){
            this.horizontal[row][col+i] = true;
            justFilled[i] = (map[row][col+i] == '.');
            if(justFilled[i]){
                map[row][col+i] = word.charAt(i);
            }
        }
        else{
            this.vertical[row+i][col] = true;
            justFilled[i] = (map[row+i][col] == '.');
            if(justFilled[i]){
                map[row+i][col] = word.charAt(i);
            }
        }
    }
    wordCount += 1;
    return new Placement(word, row, col, horizontal, justFilled);
}

/**
 * Removes a word from its place on the grid using its placement receipt
 * @param placement  word to be placed
 *
 * @return      an updated grid with dots instead of letters of the removed word
 */

public void remove (Placement placement){
    String word = placement.getWord();
    int row = placement.getRow();
    int col = placement.getCol();
    boolean horizontal = placement.isHorizontal();
    boolean[] justFilled = placement.getJustFilled();

    for(int i=0; i<word.length(); i++){
        if(horizontal){
            if(justFilled[i]){
                map[row][col+i] = '.';
            }
            this.horizontal[row][col+i] = false;
        }
        else{
            if(justFilled[i]){
                map[row+i][col] = '.';
            }
            this.vertical[row+i][col] = false;
        }
    }
    wordCount -= 1;
}

/**
 * Indicates whether or not a word can be placed in a certain position on the grid
 * @param word  word to be placed
 * @param row  row number
 * @param col  col number
 * @param horizontal  true if word is placed horizontal, false for vertical

 * @return       true if placement is possible, false if not
 */

public boolean canPlace(String word, int row, int col, boolean horizontal){
    if (row<0 || col<0 || row>=height || col>=width){
        return false;
    }
    if (horizontal){
        if ((col + word.length() - 1>=width)){
            return false;
        }
    }
    else{
        if ((row + word.length() - 1>=height)){
            return false;
        }
    }

    if(horizontal){
        if(!isEmptyOrOutside(row, col-1) || !isEmptyOrOutside(row, col + word.length())){
            return false;
        }
    }

    else{
        if(!isEmptyOrOutside(row-1, col) || !isEmptyOrOutside(row + word.length(), col)){
                return false;
        }
    }

    int crossings = 0; //counter for how many shared letters there are on a grid

    for(int i=0; i<word.length(); i++){
        
        int r;
        int c;
        if (horizontal){
            r = row;
            c = col + i;
        }
        else{
            r = row + i;
            c = col;
        }

        if(map[r][c] == '.'){
            if(horizontal){
                if(!isEmptyOrOutside(r - 1, c) || !isEmptyOrOutside(r + 1, c)) {
                    return false;
                }
            }
            else{
                if(!isEmptyOrOutside(r, c - 1) || !isEmptyOrOutside(r, c + 1)) {
                    return false;
                }
            }
        }

        else if (map[r][c] == word.charAt(i)){
            if(horizontal){
                if(this.horizontal[r][c] == true){
                    return false;
                }
                else{
                    crossings +=1;
                }
            }
            
            else{
                if(this.vertical[r][c] == true){
                    return false;
                }
                else{
                    crossings +=1;
                }
            }
        
        }
        
        else{
            return false;
        }
    }
    if(crossings == 0 && wordCount > 0){
        return false;
        
    }
    return true;
}

/**
 * Helper method to check if a cell is empty or outside the grid
 * @param r  row number
 * @param c  col number

 * @return       true if invalid position, false if valid position
 */

private boolean isEmptyOrOutside(int r, int c){ 
    if (r<0 || c<0 || r>=height || c>=width){
        return true;
    }
    return map[r][c] == '.';

}
}
