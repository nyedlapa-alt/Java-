import java.util.*;
import java.lang.*;
public class stringvowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] words = str.split(" ");
        ArrayList<String> list = new ArrayList<String>();
        for(String word: words){
            list.add(word);
        }
        String sr = String.join("", list);
        char[] ch = sr.toCharArray();
        int vowels= 0;
        int consonants = 0;
        for(char c: ch)
        {
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
                vowels++;
            }
            else if((c>='a'&& c<='z')||(c>='A'&& c<='Z')){
                consonants++;
            }
        }
        System.out.println("Number of vowels: "+vowels);
        System.out.println("Number of consonants: "+consonants);
    }
}
