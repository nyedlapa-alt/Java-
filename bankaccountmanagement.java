 class account {
    int accountnumber;
    int balence;
    String name;

account(){
 int accountnumber=0;
 int balence=0;
 String name="unkown";
}
account(int a,int b,String n){
    accountnumber=a;
    balence=b;
    name=n;

}
void display(){
    System.out.println("accoountnumber:"+accountnumber);
    System.out.println("name:"+name);
    System.out.println("balence:"+balence);
}
 }
 public class bankaccountmanagement {
    public static void main(String[]args){
        account s1= new account();
        s1.display();
        account s2= new account(1234556,69000,"tejaa");
        s2.display();
    }
 }
