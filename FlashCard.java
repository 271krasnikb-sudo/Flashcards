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
        info.useDelimiter("[#\\n\\r]");  
        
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

        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        if(map.containsKey(input)){
            System.out.println(map.get(input));
        } else{
            System.out.println("No information available.");
            System.out.println("Please add information for that term: ");
            String val = scan.next();
           map.put(input, val);
        }
        
    }
} 
