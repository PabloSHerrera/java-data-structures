/**
 * @author Pablo Herrera
 * @since 19/05/2022
 */

import java.util.Scanner;

public class Menu {

    private Scanner scanner;


    Menu(){
        scanner = new Scanner(System.in);
    }

    public void print(String string) {
        System.out.println(string);
    }

    /**
     * Shows the program menu
     * @return option chosen from the menu
     */
    public int showOptions() {
        print("Choose an option from the menu");
        print("1. Get the shortest path between two cities");
        print("2. Get the center of the graph");
        print("3. Show the adjacency matrix of the graph");
        print("4. Remove a connection between two cities");
        print("5. Add a new connection between two cities");
        print("6. Exit");

        int option = 0;
        while (option < 1 || option > 6) {
            try {
                option = scanner.nextInt();
            } catch (Exception e) {
                scanner.nextLine();
                print("\nEnter a value from the menu\n");
                option = 0;
            }
        }
        return option;
    }

    /**
     * Asks the user for the city of origin
     * @return city of origin
     */
    public String askOrigin() {
        print("\nEnter the city of origin");
        scanner.nextLine();
        return scanner.nextLine();
    }

    /**
     * Asks the user for the destination city
     * @return destination city
     */
    public String askDestination() {
        print("\nEnter the destination city");
        return scanner.nextLine();
    }

    /**
     * Asks the user for the distance between two cities
     * @return distance between the cities
     */
    public float askDistance() {
        print("\nEnter the distance in km");
        while (true) {
            try {
                return scanner.nextFloat();
            } catch (Exception e) {
                print("\nEnter a valid value");
                return askDistance();
            }
        }
    }

    /**
     * Asks the user why the connection between the cities is removed
     */
    public void askReason(){
        print("Enter the reason why the road between these cities is blocked");
        scanner.nextLine();
    }
}