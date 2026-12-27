/**
 * Class that reads file and add the element to the heap
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.PriorityQueue;

public class Files {
    /**
     * reads file and add element to heap
     * @param path path of file
     * @return priority queue
     * @throws IOException if file not found, throws exception
     */
    public static PriorityQueue<Patient> read(String path) throws IOException {
        PriorityQueue<Patient> pq = new PriorityQueue<>();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;
        while((line = reader.readLine()) != null){
            String[] patient_information = line.split(",");
            pq.add(new Patient(patient_information[0],patient_information[1],patient_information[2]));
        }
        reader.close();
        return pq;
    }
}

