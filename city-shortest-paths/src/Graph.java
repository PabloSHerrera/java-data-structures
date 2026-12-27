/**
 * @author Pablo Herrera
 * @Since 19/05/2022
 */

import java.util.HashMap;

public class Graph {


    private Matrix matrix;
    private HashMap<String, Integer> String_Integer = new HashMap<>();
    private HashMap<Integer, String> Integer_String = new HashMap<>();
    private Matrix cost;
    private Matrix paths;
    private int size = 0;
    private boolean modified = false;

    /**
     * Creates an empty graph, using an empty matrix
     */
    Graph(){
        matrix = new Matrix();
    }

    /**
     * Adds a node to the graph
     * @param city_name city to add to the graph
     */
    public void addNode(String city_name) {
        if (!String_Integer.containsKey(city_name)) {
            size++;
            String_Integer.put(city_name, size);
            Integer_String.put(size, city_name);
            matrix.addRowAndColumn();
            addEdge(city_name, city_name, 0);
            modified = true;
        }
    }

    /**
     * Adds an edge to the graph
     * @param origin start node
     * @param destination end node
     * @param dist weight between the nodes
     */
    public void addEdge(String origin, String destination, float dist) {
        addNode(origin);
        addNode(destination);
        int from = String_Integer.get(origin);
        int to = String_Integer.get(destination);
        if (matrix.get(from, to) > dist) {
            matrix.setData(from, to, dist);
            modified = true;
        }
    }

    /**
     * Returns the edge between two nodes
     * @param origin start node
     * @param destination end node
     * @return edge between the nodes
     */
    public float getEdge(String origin, String destination) {
        addNode(origin);
        addNode(destination);
        return matrix.get(String_Integer.get(origin), String_Integer.get(destination));
    }

    /**
     * Floyd's algorithm: shortest distance between every pair of nodes
     */
    public void FloydAlgo() {
        cost = matrix.generateCopy();
        paths = new Matrix(size, true);

        for (int k=1; k<=size; k++) {
            for (int i=1; i<=size; i++) {
                for (int j=1; j<=size; j++) {
                    if (cost.get(i, j) > cost.get(i, k) + cost.get(k, j)) {
                        cost.setData(i, j, cost.get(i, k) + cost.get(k, j));
                        if (i != j) {
                            paths.setData(i, j, k);
                        }
                    }
                }
            }
        }
        modified = false;
    }

    /**
     * Returns the center of the graph, using Floyd's algorithm
     * @return center of the graph
     */
    public String center() {
        if (modified) {
            FloydAlgo();
        }
        int id = cost.LowestIndex();
        String city = Integer_String.get(id);
        if (city == null) {
            return "The graph has no center";
        }
        return "Center: " + city;
    }

    /**
     * Finds the shortest path between two nodes
     * @param origin start node
     * @param destination end node
     * @return shortest path, taking the weights of the edges into account
     */
    public String ShortestPath(String origin, String destination) {
        int from = String_Integer.get(origin);
        int to = String_Integer.get(destination);

        if (modified) {
            FloydAlgo();
        }

        if (cost.get(from, to) == cost.Infinity) {
            return "There is no path between " + origin + " and " + destination;
        }

        String txt = "Distance: " + cost.get(from, to).toString() + "\n";

        return txt + path(from, to, origin + "->") + destination;


    }

    /**
     * Builds the shortest path
     * @param i matrix position of the start node
     * @param j matrix position of the end node
     * @param txt text built so far
     * @return text with the full path
     */
    private String path(int i, int j, String txt) {
        if (paths.get(i, j) != 0) {
            txt = path(i, (int) paths.get(i, j).floatValue(), txt);
            txt += Integer_String.get((int) paths.get(i, j).floatValue()) + "->";
            txt = path((int) paths.get(i, j).floatValue(), j, txt);
            return txt;
        }
        return txt;
    }

    /**
     * Removes an edge from the graph
     * @param origin start node
     * @param destination end node
     */
    public void deleteEdge(String origin, String destination) {
        int from = String_Integer.get(origin);
        int to = String_Integer.get(destination);
        matrix.setData(from, to, matrix.Infinity);
        modified = true;
    }

    /**
     * Converts the graph to readable text
     * @return adjacency matrix of the graph
     */
    @Override
    public String toString() {
        String txt = "";
        for (int i=1; i<size+1; i++) {
            txt += Integer_String.get(i) + ", ";
        }
        return txt.substring(0, txt.length() - 2) + "\n" + matrix.toString();
    }

    /**
     * Returns the matrix of paths
     * @return matrix of paths
     */
    public Matrix getPaths() {
        return paths;
    }

    /**
     * Returns the matrix of weights between nodes
     * @return matrix of weights
     */
    public Matrix getCost() {
        return cost;
    }
}