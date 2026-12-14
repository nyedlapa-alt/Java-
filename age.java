import java.util.Scanner;
 class InvalidAgeException extends Exception{
     public InvalidAgeException(String str){
         super(str);
     }
 }
    public class age {
        public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            try{
                System.out.println("enter youur age");
                int age = sc.nextInt();
                if(age<0){
                    throw new InvalidAgeException("Error: Invalid age. Please enter an age between 0 and 150.");
                }
                else if (age>150){
                    throw new InvalidAgeException("Error: Invalid age. Please enter an age between 0 and 150.");
                }
                else{
                    System.out.println("Age is valid!");
                }
            }
            catch (InvalidAgeException e){
                System.out.println(e.getMessage());
            }
        }
    }
