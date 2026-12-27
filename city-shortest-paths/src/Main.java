/**
 * Universidad del Valle de Guatemala
 * Algorithms and Data Structures
 * Worksheet 9
 * @author Pablo Herrera
 * @since 19/05/2022
 */

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();
        Menu menu = new Menu();
        while(true){
            try{
                graph = GraphReader.read();
                break;
            }catch (IOException e){
                menu.print("The file guatemala_cities.txt was not found in the project. Add it and try again");
            }
        }
        int user_option = 1;
        while(user_option >= 1 && user_option <= 6){
            user_option = menu.showOptions();
            switch (user_option){
                case 1:
                    try{
                        String origin = menu.askOrigin();
                        String destination = menu.askDestination();
                        menu.print("\n"+ graph.ShortestPath(origin,destination));
                    }catch (Exception e){
                        menu.print("\nThose cities were not found, try again");
                    }
                    break;
                case 2:
                    menu.print(graph.center());
                    break;
                case 3:
                    menu.print(graph.toString());
                    break;
                case 4:
                    try{
                        String origin = menu.askOrigin();
                        String destination = menu.askDestination();
                        menu.askReason();
                        graph.deleteEdge(origin,destination);
                        menu.print("The new paths and the new center of the graph were calculated");
                        menu.print(graph.center());
                    }catch (Exception e){
                        menu.print("That path was not found");
                    }
                    break;
                case 5:
                    try{
                        String origin = menu.askOrigin();
                        String destination = menu.askDestination();
                        float distance = menu.askDistance();
                        graph.addEdge(origin,destination,distance);
                        menu.print("The new paths and the new center of the graph were calculated");
                        menu.print(graph.center());
                    }catch (Exception e){
                        menu.print("That path was not found");
                    }
                    break;
                case 6:
                    menu.print("Closing the program");
                    System.exit(0);
                    break;
            }
        }
    }
}
