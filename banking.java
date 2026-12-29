import java.util.*;
class InvalidAmountException extends Exception{
    public InvalidAmountException(String str){
        super(str);
    }
}
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String str){
        super(str);
    }
}
class banking{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        double amount = sc.nextDouble();
        try{
            if(balance<0){
                throw new InvalidAmountException("Exception occurred: InvalidAmountException: Amount cannot be negative");
            }
            else if(balance+amount<0){
                throw new InsufficientBalanceException("Exception occurred: InsufficientBalanceException: Insufficient balance");
            }
            else{
                balance = balance + amount;
                System.out.println("Transaction successful. Remaining balance: " + balance);
            }
        }
        catch (InvalidAmountException e){
            System.out.println(e.getMessage());
        }
        catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }

    }
}