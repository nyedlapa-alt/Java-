import java.util.*;
class inheritanceofprice{
    Scanner sc = new Scanner(System.in);
    double price= sc.nextDouble();
}
class discountedproduct extends inheritanceofprice{
    Scanner sc = new Scanner(System.in);
    private double discount = sc.nextDouble();
    public void calculateSellingPrice(){
        if(discount<0 || discount>1){
            System.out.println("not applicable");
        }
        else{
             double sellingPrice = price*(1-discount);
    System.out.println("Selling Price: "+sellingPrice);}
        }
       
    public static void main(String[]args){
        discountedproduct dp = new discountedproduct();
        dp.calculateSellingPrice();
    }
}