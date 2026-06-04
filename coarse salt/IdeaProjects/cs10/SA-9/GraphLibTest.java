import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GraphLibTest {

    /**
     * Test program for graph interface
     * @author Tim Pierson, Dartmouth CS10, Winter 2026, baed on prior term code
     */

    public static void main(String[] args) {
        Graph<String, String> relationships = new AdjacencyMapGraph<String, String>();

        relationships.insertVertex("A");
        relationships.insertVertex("B");
        relationships.insertVertex("C");
        relationships.insertVertex("D");
        relationships.insertVertex("E");

        relationships.insertDirected("A", "B", "follower");
        relationships.insertDirected("A", "C", "follower");
        relationships.insertDirected("A", "D", "follower");
        relationships.insertDirected("A", "E", "follower");
        relationships.insertDirected("B", "A", "follower");
        relationships.insertDirected("B", "C", "follower");
        relationships.insertDirected("C", "A", "follower");
        relationships.insertDirected("C", "B", "follower");
        relationships.insertDirected("C", "D", "follower");
        relationships.insertDirected("E", "B", "follower");
        relationships.insertDirected("E", "C", "follower");

        System.out.println(relationships);

        System.out.println("random walk:");
        System.out.println(GraphLib.randomWalk(relationships, "A", 3));

        System.out.println("In degree list:");
        System.out.println(GraphLib.verticesByInDegree(relationships));



    }
}





//GRAPH LIB CODE (put into another file to test)
//
//
//import java.util.*;
//
///**
// * Library for graph analysis
// * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2016
// * @author Tim Pierson, Dartmouth CS10, provided for Winter 2026
// */
//
//public class GraphLib {
//    /**
//     * Takes a random walk from a vertex, up to a given number of steps
//     * So a 0-step path only includes start, while a 1-step path includes start and one of its out-neighbors,
//     * and a 2-step path includes start, an out-neighbor, and one of the out-neighbor's out-neighbors
//     * Stops earlier if no step can be taken (i.e., reach a vertex with no out-edge)
//     *
//     * @param g     graph to walk on
//     * @param start initial vertex (assumed to be in graph)
//     * @param steps max number of steps
//     * @return a list of vertices starting with start, each with an edge to the sequentially next in the list;
//     * null if start isn't in graph
//     */
//
//    public static <V, E> List<V> randomWalk(Graph<V, E> g, V start, int steps) {
//        // TODO: your code here
//
//        int step = 0;
//
//        List<V> path = new ArrayList<V>();
//        path.add(start);
//
//        if (!g.hasVertex(start)) {
//            System.out.println("this node is not on the graph");
//        }
//
//        while (step < steps) {
//            int neighborsize = g.outDegree(start);
//            Random rand = new Random();
//            if (neighborsize > 0) {
//                int randomnumber = rand.nextInt(neighborsize);
//
//                int counter = 0;
//                //V current = null;
//                for (V i : g.outNeighbors(start)) {
//                    if (counter == randomnumber) {
//                        start = i;
//                        break;
//                    }
//                    counter += 1;
//                }
//                path.add(start);
//                step += 1;
//
//            }
//        }
//        return path;
//    }
//
//
//    /**
//     * Orders vertices in decreasing order by their in-degree
//     * @param g graph
//     * @return list of vertices sorted by in-degree, decreasing (i.e., largest at index 0)
//     */
//
//    public static <V, E> List<V> verticesByInDegree(Graph<V, E> g) {
//        // TODO: your code here
//        List<V> indegreelist = new ArrayList<V>();
//
//        for (V i : g.vertices()) {
//            indegreelist.add(i);
//        }
//
//        indegreelist.sort((a, b) -> g.inDegree(b) - g.inDegree(a));
//
//        return indegreelist;
//    }
//
//}

