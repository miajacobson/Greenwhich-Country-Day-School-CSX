/**
 * GoldHunt - uses new instance of pathfinder to print out the shortest path
 *
 * usage: java GoldHunt [YOURMAP.txt]
 *
 * @author Mia Jacobson 2026
 */

public class GoldHunt {

    public static void main(String[] args){
        if (args.length !=1){ // if there are no maps provided
            System.err.println(args[0] + " invalid. Must enter one map file");
            System.exit(1); 
        }
        GameMap map = null;

        try{
            map = GameMap.fromFile(args[0]);
        }
        catch (Exception e){
            System.err.println("can't read" + args[0] + " " + e.getMessage());
            System.exit(1);
        }
        Pathfinder pathfinder = new Pathfinder(map);
        String path = pathfinder.findPathString(map.getPlayerPosition(), map.getGoldPosition());
        if (path == null){
            System.err.println("path to gold not possible");
            System.exit(1);
        }
        System.out.println(path);
    }
    
}
