import java.util.*;
import java.lang.*;
public class stringdupilicate { 
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] words = str.split(" ");
        ArrayList<String> list = new ArrayList<String>();
        for(String word: words){
            list.add(word);
        }
        ArrayList<String> duplicates = new ArrayList<String>();
        for(String word: list){
            if(!duplicates.contains(word)){
                continue;
            }
            else{
                duplicates.add(word);
            }
        }
        if (duplicates.isEmpty()){
            System.out.println("No duplicates found");
        }
        else{
            System.out.println("Duplicate words are: ");
            for(String word: duplicates){
                System.out.println(word);
            }
        }



        
    }
    
}
