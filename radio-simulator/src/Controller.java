/**
 * @author Pablo Herrera, Pedro Marroquin & Jose Auyon
 * @since 22/01/2022
 * @version 2.0
 * 
 * Part of the radio simulator.
 */
import java.util.Scanner;
public class Controller {
    Controller(){}
    Scanner scanner = new Scanner(System.in);
    InputValidator validator = new InputValidator();
    RadioObject userRadio = new RadioObject();
/**
 * Runs the program. It takes no parameters and returns nothing.
 */
    public void ProgramLogic(){
        String user_entry;//text typed by the user
        int option_chosen;//menu option as an int
        boolean val_entry;//whether the input is valid
        boolean RunRadio = true;//keeps the loop running

        if(userRadio.isOn() == false){
            userRadio.turnOnOff();
        }
        if(userRadio.isOn() == true){
            System.out.println("The radio is off. Do you want to turn it on and start the simulation?");
            System.out.println("1. Yes, turn it on");
            System.out.println("2. No, exit the simulation");
//checks the input against the options above
            do{
                user_entry = scanner.nextLine();
                val_entry = validator.ConfirmationMenu(user_entry);
            }while(val_entry == false);
            option_chosen = Integer.parseInt(user_entry);
//turns the radio on and shows the menu for the current band
            switch(option_chosen){
                case 1:
                System.out.println("Welcome to the radio");
                while(RunRadio == true){
                //options available for the current band

                    System.out.println("-------------------------Current Station------------------------");
                    System.out.println("You are listening to "+userRadio.getStation());
                    System.out.println("-------------------------Menu--------------------------");
                    System.out.println("Choose an option from the menu\n");
                    System.out.println("1. Next station");
                    System.out.println("2. Previous station");
                    System.out.println("3. Go to one of my favorite stations on this band");
                    System.out.println("4. Add the current station to favorites");
                    if(userRadio.getFrequency() == true){
                        System.out.println("5. Switch to FM");
                    }
                    else{
                        System.out.println("5. Switch to AM");
                    }
                    System.out.println("6. Turn the radio off and exit");

                //validates the menu option
                do{
                    user_entry = scanner.nextLine();
                    val_entry = validator.val_menu_entry(user_entry);
                }while(val_entry == false);
                option_chosen = Integer.parseInt(user_entry);
                //menu options
                switch(option_chosen){
                    //next station
                    case 1:
                    userRadio.nextStation(userRadio.getFrequency());
                    break;

                    case 2:
                    userRadio.prevStation(userRadio.getFrequency());
                    break;

                    case 3:
                    System.out.println("Enter the memory slot of the favorite station you want to listen to");
                    do{
                        user_entry = scanner.nextLine();
                        val_entry = validator.MemoryPositions(user_entry);
                    }while(val_entry == false);
                    option_chosen = Integer.parseInt(user_entry);
                    userRadio.getSavedStation(option_chosen);
                    break;

                    case 4:
                    System.out.println("The current station will be added to your favorites\nWhich memory slot do you want to use?");
                    do{
                        user_entry = scanner.nextLine();
                        val_entry = validator.MemoryPositions(user_entry);
                    }while(val_entry == false);
                    option_chosen = Integer.parseInt(user_entry);
                    userRadio.saveStation(option_chosen, userRadio.getStation());
                    System.out.println("The station was added to your favorites");
                    break;

                    case 5:
                    userRadio.switchAMFM();
                    break;

                    case 6:
                    System.out.println("You turned the radio off. Exiting the simulation...");

                    validator.ShutDownWarning();

                    System.exit(0);
                    break;


                }
            }//end of loop
                break;

                case 2:
                System.out.println("Exiting the simulation...");
                try {
                    Thread.sleep(3500);//shows the message for 3.5 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.exit(0);
                break;
            }
        }

    }//method finish
}//class finish
