import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Find all connected groups in a graph of cities.
 *
 * @author Tim Pierson, Dartmouth CS10, Fall 2024, based on idea from Pratim Chowdhary
 */
public class PD5_cliques {

    /**
     * Find all groups (sometimes called cliques) of cities connected to each other
     * @param graph AdjacencyMapGraph of cities (Strings), not using edge labels here
     * @return List where each entry is a List of connected cities.
     */
    public static List<ArrayList<String>> findGroups(Graph<String,String> graph) {
        List<ArrayList<String>> groups = new ArrayList<ArrayList<String>>(); //each group is a clique
        Set<String> visited = new HashSet<String>(); //track cities visited
        //TODO: Your code here
        //loop over all vertices in graph
        //skip if vertex already visited
        //if found unvisted vertex, create new list of connected cities
        //create list of vertices toVisit, initial just this one
        //loop until no vertices toVisit
        //remove vertex to visit, mark visited, add to list of connected cities
        //loop over neighbors
        //add unvisited neighbors toVisit
        //add list to groups
        return groups;
    }

    public static void main(String [] args) {
        Graph<String,String> g = new AdjacencyMapGraph<String, String>();

        //add vertices
        g.insertVertex("Hanover"); g.insertVertex("Boston");
        g.insertVertex("Washington D.C."); g.insertVertex("Los Angeles");
        g.insertVertex("Paris"); g.insertVertex("Berlin");
        g.insertVertex("Sydney"); g.insertVertex("Melbourne");
        g.insertVertex("Honolulu");

        //add edges (not using edge labels)
        g.insertUndirected("Hanover", "Boston", null);
        g.insertUndirected("Boston", "Washington D.C.", null);
        g.insertUndirected("Washington D.C.", "Los Angeles", null);
        g.insertUndirected("Los Angeles", "Hanover", null);
        g.insertUndirected("Paris", "Berlin", null);
        g.insertUndirected("Sydney", "Melbourne", null);


        System.out.println(findGroups(g));
        // should produce:
        // [[Hanover, Los Angeles, Boston, Washington D.C.], [Berlin, Paris], [Honolulu], [Sydney, Melbourne]]
    }


}
