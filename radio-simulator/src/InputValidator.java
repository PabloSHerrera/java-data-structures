/**
 * @author Pablo Herrera 
 * @since 22/01/2022
 * @version 1.3
 * 
 * Handles invalid input. It checks that the user enters valid data within the allowed options.
 */
public class InputValidator {
    InputValidator(){}
/**
 * Checks the option chosen in the main menu
 * @param x text typed by the user
 * @return true if the input is valid
 */
    public boolean val_menu_entry(String x){
        try{
            int i = Integer.parseInt(x);
            if(i <= 0 || i > 6 ){
                System.out.println("Choose an option from the menu");
                return false;
            }else{
                return true;
            }
        }catch(Exception e){
            System.out.println("Enter a valid option");
            return false;
        }
    }
/**
 * Checks the option chosen in the start menu
 * @param x text typed by the user
 * @return true if the input is valid
 */
    public boolean ConfirmationMenu(String x){
        try{
            if(Integer.parseInt(x)<0 || Integer.parseInt(x) > 2){
                System.out.println("Enter an option from the menu");
                return false;
            }else{
                return true;
            }
        }catch(Exception e){
            System.out.println("Enter a valid value");
            return false;
        }
    }
/**
 * Checks that the number entered is a valid memory slot
 * @param x text typed by the user
 * @return true if the input is valid
 */
    public boolean MemoryPositions(String x){
        try{
            if(Integer.parseInt(x)<0 || Integer.parseInt(x) > 6){
                System.out.println("Enter a number between 1 and 6");
                return false;
            }else{
                return true;
            }
        }catch(Exception e){
            System.out.println("Enter a valid value");
            return false;
        }
    }
/**
 * Waits a moment before closing the program, so that it does not feel abrupt
 */
public void ShutDownWarning(){
    try {
        Thread.sleep(3500);//shows the message for 3.5 seconds
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}
    
}
