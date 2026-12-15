
import java.util.Scanner;
 class InvalidAgeException extends Exception
 {
     public InvalidAgeException(String str)
     {
         super(str);
     }
 }
 public class voting {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter your age: ");
            int age = sc.nextInt();
            if(age<18){
                throw new InvalidAgeException("Exception occurred: InvalidAgeException: Age is not valid to vote");
            }
            else if(age>=18){
                System.out.println("You are eligible to vote");
            }
            else{
                System.out.println("An error occurred: ");
            }
        }
        catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }

    }
 }
