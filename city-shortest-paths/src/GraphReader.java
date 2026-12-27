import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;

public class GraphReader {

    /**
     * Reads the graph from the file. The method is static, so no object is needed
     * @return graph
     * @throws IOException if the file is not found
     */
    public static Graph read() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("guatemala_cities.txt"));
        String row;
        Graph g = new Graph();
        while ((row = reader.readLine()) != null){
            String[] data = row.split(" ");
            g.addEdge(data[0], data[1], Float.valueOf(data[2]));
        }
        reader.close();
        return g;
    }
}