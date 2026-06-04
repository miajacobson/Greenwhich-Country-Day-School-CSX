import java.util.*;

/**
 * Library for graph analysis
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2016
 * @author Tim Pierson, Dartmouth CS10, provided for Winter 2026
 * @author Jane Rathbun Dartmouth CS10 Winter 2026
 *  @author Mia Jacobson Dartmouth CS10 Winter 2026
 *
 *
 */
public class GraphLib {
    /**
     * Takes a random walk from a vertex, up to a given number of steps
     * So a 0-step path only includes start, while a 1-step path includes start and one of its out-neighbors,
     * and a 2-step path includes start, an out-neighbor, and one of the out-neighbor's out-neighbors
     * Stops earlier if no step can be taken (i.e., reach a vertex with no out-edge)
     * @param g		graph to walk on
     * @param start	initial vertex (assumed to be in graph)
     * @param steps	max number of steps
     * @return		a list of vertices starting with start, each with an edge to the sequentially next in the list;
     * 			    null if start isn't in graph
     */
    public static <V,E> List<V> randomWalk(Graph<V,E> g, V start, int steps) {
        if (!g.hasVertex(start)) return null;

        List<V> walk = new ArrayList<>();
        Random rand = new Random();

        V curr = start;
        walk.add(curr);

        for (int i = 0; i < steps; i++) {

            List<V> nbrs = new ArrayList<>();
            for (V n : g.outNeighbors(curr)) nbrs.add(n);


            if (nbrs.size() == 0) break;


            curr = nbrs.get(rand.nextInt(nbrs.size()));
            walk.add(curr);
        }

        return walk;
    }

    /**
     * Orders vertices in decreasing order by their in-degree
     * @param g		graph
     * @return		list of vertices sorted by in-degree, decreasing (i.e., largest at index 0)
     */
    public static <V,E> List<V> verticesByInDegree(Graph<V,E> g) {
        Map<V, Integer> indeg = new HashMap<>();
        for (V v : g.vertices()) indeg.put(v, 0);

        for (V u : g.vertices()) {
            for (V v : g.outNeighbors(u)) {
                indeg.put(v, indeg.get(v) + 1);
            }
        }

        // put in list
        List<V> verts = new ArrayList<>();
        for (V v : g.vertices()) verts.add(v);

        // sort  indegree descending
        verts.sort(new Comparator<V>() {

            public int compare(V a, V b) {
                return Integer.compare(indeg.get(b), indeg.get(a));
            }
        });

        return verts;
    }

    /**
     *BFS to find shortest path tree for a current center of the universe
     * @param g - original graph to search
     * @param source - root vertex to start search from
     * @return shortest path tree as graph containing all reachable verticies,
     * directed edges, child points to parent
     *
     */
    public static <V,E> Graph<V,E> bfs(Graph<V,E> g, V source){
        Graph<V,E> tree = new AdjacencyMapGraph<>(); // make new empty graph

        if (g == null || source == null) return tree;
        if (!g.hasVertex(source)) return tree; // if source not in g return empty tree

        tree.insertVertex(source);

        // track which vertices we have already seen,
        // first time we see it = shortest path so only want the first time
        Set<V> visited = new HashSet<>();
        visited.add(source);

        // layers outward from source
        Queue<V> queue = new LinkedList<>();
        queue.add(source);

        // repeat pop next vertex and explore neighbors
        while (!queue.isEmpty()){

            V u = queue.remove(); // next vertex to explore

            // look at all out neighbors of u
            for (V v : g.outNeighbors(u)){

                if (visited.contains(v)) continue; // skip if visited

                visited.add(v);
                queue.add(v);

                if (!tree.hasVertex(v)) tree.insertVertex(v);

                // label tree edge with same label at g ( movie titles)
                E label = g.getLabel(v,u);

                // child v points to parent u
                tree.insertDirected(v,u, label);

            }

        }

        return tree;
    }

    /**
     * given a shortest path tree - edges child to parent -
     * constructs path from vertex given to root
     * @param tree - shortest path tree produced by bfs
     * @param v - starting vertex whose path to root we are finding
     * @return  list of vertices along path from v to root
     *
     */
    public static <V,E> List<V> getPath(Graph<V,E> tree, V v){
        List<V> path = new ArrayList<>();

        if (tree == null || v == null) return path;
        if (!tree.hasVertex(v)) return path;

        // start at v and move up towards root
        V curr = v;
        path.add(curr);

        // until we reach root (has no out neighbors)
        while(tree.outDegree(curr) > 0){

            // only had 1 outneighbor - its parent
            Iterator<V> it = tree.outNeighbors(curr).iterator();
            V parent = it.next();

            path.add(parent);
            curr = parent;
        }

        return path;
    }

    /**
     * finds which verticies are present in graph but not subgraph - disconnected verticies
     * @param graph - full graph
     * @param subgraph - bfs tree
     * @return set of verticies that are in graph but not in subgraph
     *
     */
    public static <V,E> Set<V> missingVertices(Graph<V,E> graph, Graph<V,E> subgraph){

        Set<V> missing = new HashSet<>();

        if(graph == null) return missing;

        // loop over every vertex in full graph
        for (V v : graph.vertices()){

            // if subgraph is null than every vertex is missing, check if subgraph has v
            if (subgraph == null || !subgraph.hasVertex(v)){
                missing.add(v);
            }
        }

        return missing;
    }

    /**
     * finds average distance in edges from root to all other verticies in the shortest path tree
     * @param tree - shortest path tree from bfs
     * @param root - center of universe
     * @return avg distance from root to all reachable verticies
     */
    public static <V,E> double averageSeparation(Graph<V,E> tree, V root){
        if (tree == null || root == null ||!tree.hasVertex(root)) return 0;

        if (tree.numVertices() <= 1) return 0;

        return (double) totalSeparation(tree, root, 0)/ (tree.numVertices()-1);
    }

    private static <V,E> int totalSeparation (Graph<V,E> tree, V root, int currentSeparation){//helper for average separation
        int total = currentSeparation;


        for (V vertex : tree.inNeighbors(root)){
            total = total + totalSeparation(tree, vertex, currentSeparation +1);

        }

        return total;
    }









    public static void main(String[] args) {
        Graph<String, HashSet<String>> test = new AdjacencyMapGraph<>(); // make new empty graph

        test.insertVertex("Kevin Bacon");
        test.insertVertex("Bob");
        test.insertVertex("Alice");
        test.insertVertex("Charlie");
        test.insertVertex("Dartmouth (Earl thereof)");
        test.insertVertex("Nobody");
        test.insertVertex("Nobody's Friend");

        HashSet<String> movieA = new HashSet<>();
        test.insertUndirected("Kevin Bacon", "Bob", movieA);
        movieA.add("Movie A");

        HashSet<String> twoMovie = new HashSet<>();
        test.insertUndirected("Kevin Bacon", "Alice", twoMovie);
        twoMovie.add("Movie A");
        twoMovie.add("Movie E");

        test.insertUndirected("Alice", "Bob", movieA);

        HashSet<String> movieD = new HashSet<>();
        test.insertUndirected("Alice", "Charlie", movieD);
        movieD.add("Movie D");

        HashSet<String> movieC = new HashSet<>();
        test.insertUndirected("Bob", "Charlie", movieC);
        movieD.add("Movie C");

        HashSet<String> movieB = new HashSet<>();
        test.insertUndirected("Charlie", "Dartmouth (Earl thereof)", movieB);
        movieB.add("Movie B");

        HashSet<String> movieF = new HashSet<>();
        test.insertUndirected("Nobody", "Nobody's Friend", movieF);
        movieB.add("Movie F");
    }

}

