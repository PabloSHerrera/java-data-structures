/**
 *  @author Pablo Herrera
 *  @since January 20th, 2022
 *  @Version 5.0
 *
 *  Controller of the project, this class contains the logic needed for the project to work
 */

import javax.swing.*;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;


public class Controller {
    public void ProgramLogic() {
        ArrayList<Object> Array = new ArrayList<>();
        MyCalculator calculator = new MyCalculator();

        System.out.println("Hello, welcome to your calculator");
        File file = new File("expression.txt");

        //Program tries to find the file. By default it already exists and is called expression.txt.
        try{
            FileReader data = new FileReader(file);
            int i;
            while((i = data.read())!=-1){
                char character = (char)i;
                //each character is added to the list of Strings
                String command = String.valueOf(character);
                Array.add(command);
            }
            data.close();
            Collections.reverse(Array);

            //if the document contains any characters, the program will continue, otherwise it will end

            if(Array.isEmpty()){
                System.out.println("Your .txt file is empty, so there is nothing to calculate. Edit it and run the program again");
                System.exit(0);
            }

            else{
                //the array will be added to a Stack
                MyStack string_stack = new MyStack(Array);
                String PostfixOperation="";
                while(!string_stack.empty()){
                    PostfixOperation = PostfixOperation+string_stack.remove();
                }
                System.out.println("Postfix expression: " +PostfixOperation);
                double result = calculator.calculate(PostfixOperation);
                System.out.println("Result: "+result);
            }//if Array is not empty
        }

        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        catch(IOException e){
            JOptionPane.showMessageDialog(null,"There is no file called expression.txt in the folder. Add one to run this program");
            System.exit(0);
        }
    }
}
