import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/**
 * Pathfinder - uses BFS to find shortest path from player to gold
 *
 * @author Mia Jacobson 2026
 */

public class Pathfinder{
    private final GameMap map;

    public Pathfinder(GameMap map){
        this.map = map;
    }

/**
 * Uses stringbuilder to piece together path player took by stepping backwards
 * @param player   position of the player
 * @param gold     position of the gold
 * @return         n/a
 */

public String findPathString(Position player, Position gold){
    Map <Position, Direction> prevoius = new HashMap<>(); 
    Queue <Position> queue = new ArrayDeque<>();
    queue.add(player);
    prevoius.put(player,null);

    while (!queue.isEmpty()){
        Position pos = queue.remove();
        if (pos.equals(gold)){ // if hit gold, return letter form path
            return pathHistory(prevoius, player, gold);        
    }

    for (Direction direction : Direction.values()){
        Position newPos = pos.newPosition(direction);
        if (map.isValidMove(newPos) && !prevoius.containsKey(newPos)){ //if move of the new position is possible and in map
            queue.add(newPos);
            prevoius.put(newPos, direction); // list the new position and the direction it took to get there as a k/v pair in the map
        }
    }
    }
    return null;
}

/**
 * Uses stringbuilder to piece together path player took by stepping backwards
 * @param prevoius map of positions and direction it took to get there
 * @param player   position of the player
 * @param gold     position of the gold
 * @return         letter sequence of path to gold
 */

public String pathHistory(Map<Position, Direction> previous, Position player, Position gold){
    StringBuilder sequence = new StringBuilder(); //instantiates new stringbuilder
    Position pos = gold;
    while (!pos.equals(player)){
        Direction direction = previous.get(pos);
        sequence.append(direction.getMarker());
        pos = new Position(pos.getRow() - direction.getRowChange(), pos.getCol() - direction.getColChange());
    }
    return sequence.reverse().toString(); //reverses backwards step to be forward path
}
}