import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


/**
 * GameMap - defines bounds and attributes of the map
 * 
 * @author Mia Jacobson 2026
 */

public class GameMap {
    //vars for map symbols
    private static char player = '@'; 
    private static char gold = '*';
    private static char empty_room = '.';
    private static char empty_passage = '#';


    private final char[][] map;
    private final int NR; //number of rows
    private final int NC; //number of columns
    private Position playerPosition;
    private Position goldPosition;
    

public GameMap(List<String>mapRows){ 
    NR = mapRows.size();
    int maxColumns = 0;
    for (String row : mapRows){ //calculates number of cols
        maxColumns = Math.max(maxColumns, row.length());
        }
    NC = maxColumns;
 
    map = new char[NR][NC];
    int numPlayers = 0;
    int numGolds = 0;

    for (int i=0; i<NR; i++){
        String row = mapRows.get(i);
        char pos;
        for (int j=0; j<NC; j++){
            
            if (j<row.length()){
                pos = row.charAt(j);
            }
            else{
                pos = ' ';
            }
            map[i][j] = pos;
            if (pos == player){
                playerPosition = new Position(i,j);
                numPlayers +=1; // increments player number by 1 for later checks of board validity
            }
            else if (pos == gold){
                goldPosition = new Position(i,j);
                numGolds +=1; // increments gold number by 1 for later checks of board validity
            }
   
        }
        
       
    }
    
    if (numPlayers != 1 || numGolds != 1){ //edge case for 0 or more than 1 player or gold
            throw new IllegalArgumentException("Map must contain exactly one player and one gold");
    }
}

public static GameMap fromFile(String filename) throws IOException{
    List<String> mapRows = Files.readAllLines(Path.of(filename));

    mapRows.replaceAll(row -> row.replace("\r", ""));
    return new GameMap(mapRows);
}

 //getters
public int getmapRows(){
    return NR;
}
public int getmapColumns(){
    return NC;
}

public Position getplayer(){
    return playerPosition;
}

public Position getgold(){
    return goldPosition;
}

public Position getPlayerPosition() {
    return playerPosition;
}

public Position getGoldPosition() {
    return goldPosition;
}

/**
 * Determines if position on the map is valid
 * @param pos  current position on the grid
 * @return     t/f
 */
public boolean isValidPosition(Position pos){
    int row = pos.getRow();
    int col = pos.getCol();
    return row >= 0 && row < NR && col >= 0 && col < NC;
}

/**
 * Determines if move is valid
 * @param pos  current position on the grid
 * @return     t/f
 */
public boolean isValidMove(Position pos){
    if (!isValidPosition(pos)){
        return false;
    }
    
    char mark = map[pos.getRow()][pos.getCol()];
    return (mark == empty_room || mark == empty_passage || mark == gold);

    }
}   
