import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.Map;
import java.util.HashMap;

import java.util.List;
import java.util.ArrayList;

import java.util.Set;
import java.util.HashSet;

import java.util.Scanner;

import java.io.*;
import java.util.*;

/**
 * @author Jane Rathbun Dartmouth CS10 Winter 2026
 *  @author Mia Jacobson Dartmouth CS10 Winter 2026
 *
 */

public class BaconGame {
    private Map<String, String> actorMap;
    private Map<String, String> movieMap;
    private Map<String, List<String>> movieActorMap;

    public Map<String, String> readActorFile(String filename) {//hashmap id actor name
        Map<String, String> actorMap = new HashMap<>();

        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));


            String line;

            while ((line = reader.readLine()) != null){
                String[] strings = line.split("\\|");
                actorMap.put(strings[0], strings[1]);
            }
            reader.close();
        }

        catch(Exception e){
            System.out.println("file does not exist");

        }
        return actorMap;

    }

    public Map<String, String> readMovieFile(String filename) {
        Map<String, String> movieMap = new HashMap<>();

        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));


            String line;

            while ((line = reader.readLine()) != null){
                String[] strings = line.split("\\|");
                movieMap.put(strings[0], strings[1]);
            }
            reader.close();
        }

        catch(Exception e){
            System.out.println("file does not exist");
        }
        return movieMap;

    }

    public Map<String, List<String>> readMovieActorsFile(String filename)  { // reads movie actor file, makes map of movie to list of actors
        Map<String, List<String>> movieActorMap = new HashMap<>();


        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));

            String line;

            while ((line = reader.readLine()) != null) {
                String[] strings = line.split("\\|");
                if (!movieActorMap.containsKey(strings[0])) {
                    movieActorMap.put(strings[0], new ArrayList<>());
                }
                movieActorMap.get(strings[0]).add(strings[1]);
            }
            reader.close();
        }

        catch(Exception e){
            System.out.println("file does not exist");
        }
        return movieActorMap;
    }

    public Graph<String, Set<String>> buildActorGraph(String actorsFile, String moviesFile, String movieActorsFile){
        //build maps
        actorMap = readActorFile(actorsFile);
        movieMap = readMovieFile(moviesFile);
        movieActorMap = readMovieActorsFile(movieActorsFile);

        //make graph
        Graph<String, Set<String>> g = new AdjacencyMapGraph<>();

        // make a vert for every name
        for (String actorId : actorMap.keySet()){
            g.insertVertex(actorMap.get(actorId));
        }

        // add edges
        for (String movieId : movieActorMap.keySet()){

            String movieTitle = movieMap.get(movieId); // look up movie title

            List<String> actorIds = movieActorMap.get(movieId); // get list of actor ids that appear in movie

            for (int i = 0; i < actorIds.size(); i++) {
                for (int j = i + 1; j < actorIds.size(); j++) {

                    // get actor names
                    String actorA = actorMap.get(actorIds.get(i));
                    String actorB = actorMap.get(actorIds.get(j));

                    // If not already an edge
                    if (!g.hasEdge(actorA, actorB)) {

                        //make  new empty set to store shared movie titles
                        Set<String> sharedMovies = new HashSet<>();
                        g.insertUndirected(actorA, actorB, sharedMovies);
                    }

                    g.getLabel(actorA, actorB).add(movieTitle);
                }
            }
        }
        return g;


    }


    private  Graph<String, Set<String>> makeCenterTree(Graph<String, Set<String>> g, String center) {
        // changes center and rebuilds shortest path calls GraphLib.bfs
        return GraphLib.bfs(g, center);

    }

    private  void printPath(Graph<String, Set<String>> g, Graph<String, Set<String>> tree, String actor, String center) {
        if (g == null || tree == null || actor == null || center == null) {
            System.out.println("invalid input");
            return;
        }

        if (!g.hasVertex(actor)) {
            System.out.println(actor + " is not in the graph");
            return;
        }

        if (!tree.hasVertex(actor)) {
            System.out.println(actor + " cant be reached from " + center);
            return;
        }

        List<String> path = GraphLib.getPath(tree, actor);

        System.out.println(actor + "'s number is " + (path.size() - 1));

        //print each step in path
        for (int i = 0; i < path.size() - 1; i++) {
            String child = path.get(i);
            String parent = path.get(i + 1);

            Set<String> movies = tree.getLabel(child, parent);

            System.out.println(child + " appeared in " + movies + " with " + parent);
        }

    }

    private  void printInfinite(Graph<String, Set<String>> g, Graph<String, Set<String>> tree) {
        // get all vertices in g that arent in the bfs tree
        Set<String> missing = GraphLib.missingVertices(g, tree);

        if (missing.size() == 0) {
            System.out.println("No actors have infinite separation.");
            return;
        }
        List<String> names = new ArrayList<>(missing);

        System.out.println("Actors with infinite separation:");
        for (String name : names) {
            System.out.println(name);
        }

    }

    private  List<String> actorsByDegree(Graph<String, Set<String>> g) {

        List<String> result = new ArrayList<>();


        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> Integer.compare(g.outDegree(b), g.outDegree(a)));

        for (String actor : g.vertices()) {
            pq.add(actor);
        }

        while (!pq.isEmpty()) {
            result.add(pq.remove());
        }

        return result;
    }

    private  List<String> actorsBySeparation(Graph<String, Set<String>> tree) {
        List<String> result = new ArrayList<>();

        Map<String, Integer> separationMap = new HashMap<>();

        for (String actor : tree.vertices()) {
            int separation = GraphLib.getPath(tree, actor).size() - 1;
            separationMap.put(actor, separation);
        }

        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> Integer.compare(separationMap.get(a), separationMap.get(b)));

        // add actors to pq
        pq.addAll(separationMap.keySet());

        while (!pq.isEmpty()) {
            result.add(pq.remove());
        }

        return result;

    }


    public static void playGame(Graph<String, Set<String>> g) {

        BaconGame game = new BaconGame();

        Scanner in = new Scanner(System.in);

        String center = "Kevin Bacon";

        Graph<String, Set<String>> tree = game.makeCenterTree(g, center);

        // print initial
        System.out.println(center + " is now the center of the acting universe.");
        System.out.println("Connected actors: " + tree.numVertices() + "/" + g.numVertices());
        System.out.println("Average separation: " + GraphLib.averageSeparation(tree, center));

        // main command loop
        while (true) {
            System.out.print(center + " game > ");
            String line = in.nextLine().trim();

            // quit
            if (line.equals("q")) {
                System.out.println("Goodbye.");
                break;
            }

            //  infinite-separation actors
            else if (line.equals("i")) {
                game.printInfinite(g, tree);
            }

            //  p <name>
            else if (line.startsWith("p ")) {
                String actor = line.substring(2).trim();
                game.printPath(g, tree, actor, center);
            }

            // change center u <name>
            else if (line.startsWith("u ")) {
                String newCenter = line.substring(2).trim();

                if (!g.hasVertex(newCenter)) {
                    System.out.println(newCenter + " is not in the graph.");
                    continue;
                }

                center = newCenter;
                tree = game.makeCenterTree(g, center);

                System.out.println(center + " is now the center of the acting universe.");
                System.out.println("Connected actors: " + tree.numVertices() + "/" + g.numVertices());
                System.out.println("Average separation: " + GraphLib.averageSeparation(tree, center));
            }

            // anything else entered
            else {
                System.out.println("Unknown command.");
            }
        }    }

    public static void main(String[] args) {

        BaconGame game = new BaconGame();

        Graph<String, Set<String>> g = game.buildActorGraph(
                "PS-4/actors.txt",
                "PS-4/movies.txt",
                "PS-4/movie-actors.txt"
        );


        playGame(g);
    }
}
