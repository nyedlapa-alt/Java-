import java.util.*;
abstract class bankaccount{
    Scanner sc = new Scanner (System.in);
     final int accountnumber;
    String holdername;
    double balance;
    abstract void CalculateIntrest();
    bankaccount(){
        accountnumber = sc.nextInt();
         holdername = sc.next();
         balance = sc.nextDouble();

    }
}
    class savingsaccount extends bankaccount{
        double intrestrate = sc.nextDouble();
        savingsaccount(){
           super();
        }
        void CalculateIntrest(){
        double interest = (balance * intrestrate )/100;
        System.out.println("Interest:"+interest);

    }
    void display(){
       System.out.println("Accountnumber:"+accountnumber);
        System.out.println("holdername:"+holdername);
         System.out.println("Balance:"+balance);
         System.out.println("interestrate:"+intrestrate);
    }
}
class currentaccount extends bankaccount{
    double intrestrate = sc.nextDouble();
    currentaccount(){
        super();
    }
    void CalculateIntrest(){
        double interest = (balance * intrestrate )/100;
    }
}
final class bankname{
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
}




