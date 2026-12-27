/**
 * @author Pablo Herrera & Jorge Andrino
 * @since 8/04/2022
 * @version 1
 *
 */
import java.util.Scanner;
public class UsersView {
    Scanner scanner = new Scanner(System.in);
    UsersView(){}

    /**
     * prints the message received as a parameter
     * @param message text to show
     */
    public void showMessage(String message){
        System.out.println(message);
    }

    /**
     * gets path of the file
     * @return path written
     */
    public String getPath(){
        showMessage("Enter the path of the file");
        return scanner.nextLine();
    }
    /**
     * user press enter to get the next patient
     */
    public void getNextPatient(){
        showMessage("Press 'enter' to see the next patient");
        scanner.nextLine();
    }

}
