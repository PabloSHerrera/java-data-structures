/**
 * @author Pablo Herrera & Jorge Andrino
 * @since 8/04/2022
 * @version 1
 *
 */
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        UsersView view = new UsersView();
        PriorityQueue<Patient> pq;
        while(true) {
            try {
                pq = Files.read(view.getPath());
                break;
            }catch (Exception e){
                view.showMessage("Error, try again");
            }
        }
        while(!pq.isEmpty()){
            view.getNextPatient();
            view.showMessage(pq.remove().toString());
        }
    }
}
