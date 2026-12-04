import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        HashMap<String, String> map = new HashMap<String, String>();

        
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]+");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        
        String valueInfo = info.next();
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        while (!done) {
            done = !info.hasNext();
            if (!done) {
                key = info.next();
                value = info.next();
                map.put(key, value);
            }
        }


        info.close();

        Scanner scan = new Scanner(System.in);

        String choice = "";
        while (!choice.equals("3")) {
            System.out.println();
            System.out.println("Main Menu");
            System.out.println("1. Practice terms");
            System.out.println("2. Quiz");
            System.out.println("3. Quit");
            System.out.print("Choice: ");
            choice = scan.nextLine();
        
            if (choice.equals("1")) {
                System.out.print("Enter a " + keyInfo + " (or quit): ");
                String input = scan.nextLine();
                while (!input.equalsIgnoreCase("quit")) {
                    if(map.containsKey(input)){
                        System.out.println(map.get(input));
                    } else{
                        System.out.println("No information available.");
                        System.out.println("Please add information for that term: ");
                        String val = scan.nextLine();
                        map.put(input, val);
                        PrintWriter out = new PrintWriter(new FileWriter(fileName, true));
                       out.println();
                        out.print(input + "#" + val);
                        out.close();
                    }
                    System.out.print("Enter a " + keyInfo + " or type quit to exit: ");
                    input = scan.nextLine();
                }
            } else if (choice.equals("2")) {
                for (String k : map.keySet()) {
                    System.out.print("What is the " + valueInfo + " for " + k + "? ");
                    String answer = scan.nextLine();
                    if (answer.equalsIgnoreCase(map.get(k))) {
                        System.out.println("Correct!");
                    } else {
                        System.out.println("Incorrect.");
                    }
                }
            }
        }
        scan.close();
    }
} 
