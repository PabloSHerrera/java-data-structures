/**
 * @author Pablo Herrera & Jorge Andrino
 * @since 28/03/2022
 * Algorithms and Data Structures, worksheet 7
 */

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Association filedictionary = new Association();
        try{
            //creates the dictionaries with different keys and values
            HashMap<String,ArrayList<String>> EnglishDictionary = (HashMap<String, ArrayList<String>>) filedictionary.CreateDictEnglish();
            HashMap<String,ArrayList<String>> SpanishDictionary = (HashMap<String, ArrayList<String>>) filedictionary.CreateDictSpanish();
            HashMap<String,ArrayList<String>> FrenchDictionary = (HashMap<String, ArrayList<String>>) filedictionary.CreateDictFrench();
            //----------------------------------------------------------------------------------------------------------

            BinarySearchTree bst_english = new BinarySearchTree();
            ArrayList<String> keys = new ArrayList<>(EnglishDictionary.keySet());
            Node root = null;

            //fills the tree with the keys of the hashmap
            for(int i = 0;i<keys.size();i++){
                root = bst_english.insert(root,keys.get(i));
            }
            //-------------------------------------------------------------------------
            BinarySearchTree bst_spanish = new BinarySearchTree();
            ArrayList<String> keys_spanish = new ArrayList<>(SpanishDictionary.keySet());
            Node root_spanish = null;
            for(int i = 0;i<keys_spanish.size();i++){
                root_spanish = bst_spanish.insert(root_spanish,keys_spanish.get(i));
            }
            //---------------------------------------------------------------------------
            BinarySearchTree bst_french = new BinarySearchTree();
            ArrayList<String> keys_french = new ArrayList<>(FrenchDictionary.keySet());
            Node root_french = null;
            for(int i = 0;i<keys_french.size();i++){
                root_french = bst_french.insert(root_french,keys_french.get(i));
            }
            //------------------------------------------------------------------------------

            //prints the tree in order
            System.out.println("Welcome to the English-Spanish-French dictionary");
            System.out.println("These are all the English words in the dictionary");
            bst_english.Inorder(root);
            //------------------------------------------------------------------------------------
            //starts the file translator
            System.out.println("Choose an option from the menu");
            System.out.println("1. Translate a document");
            System.out.println("2. Exit");
            Scanner scanner = new Scanner(System.in);

            String option_keyboard;
            int option_casted;

            do{
                option_keyboard = scanner.nextLine();
            }while(Controller.validation_small(option_keyboard)==false);
            //-----------------------------------------------------------------------------------------------
            String translation="";
            option_casted = Integer.parseInt(option_keyboard);
            if(option_casted == 1){
                System.out.println("Choose the language of the file, \nEnglish/Spanish/French");
                System.out.println("E/S/F");
                String txtLanguage = scanner.nextLine();
                System.out.println("Choose the language to translate into");
                System.out.println("E/S/F");
                String translateLanguage = scanner.nextLine();

                if(txtLanguage.equals("E")){
                    translation = Controller.Translate(txtLanguage,translateLanguage,bst_english,root);
                }else if(txtLanguage.equals("S")){
                    translation = Controller.Translate(txtLanguage,translateLanguage,bst_spanish,root_spanish);
                }else if(txtLanguage.equals("F")){
                    translation = Controller.Translate(txtLanguage,translateLanguage,bst_french,root_french);
                }
                System.out.println("Translation:\n"+translation);
                System.exit(0);
            }
            else{
                System.out.println("Have a nice day");
            }
            //--------------------------------------------------------------------------------------------
        }catch (FileNotFoundException e){
            System.out.println("File not found, try again");
        }//catch block
    }//main block
}//class block
