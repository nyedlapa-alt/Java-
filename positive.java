import java.util.*;
class InvalidPositiveNumberException extends Exception{
    public InvalidPositiveNumberException(String str){
        super(str);
    }
}
public class positive {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("enter a number");
            int num = sc.nextInt();
            if(num<0){
                throw new InvalidPositiveNumberException("Invalid input. Please enter a positive integer.");
            }
            else{
                System.out.println("The number is positive."+num);
            }
        }
        catch (InvalidPositiveNumberException e){
            System.out.println(e.getMessage());
        }
    }
}
