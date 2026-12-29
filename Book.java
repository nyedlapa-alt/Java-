import java .util.*;
class Book{
    String name;
    String author;
    Book(String name,String author){
        this.name=name;
        this.author=author;
    }
}
class Fiction extends Book{
    String genre;
    Fiction(String name,String author,String genre){
        super(name,author);
        this.genre="Fantacy";
    }
}
class Fantacy extends Fiction{
    int dayslate;
    Fantacy(String name,String author,int dayslate){
        super(name,author,"Fantacy");
        this.dayslate=dayslate; 
        }
    void calculateFees(){
            double fees= dayslate*0.5;
            System.out.println("Name: "+name);
            System.out.println("Author: "+author);
            System.out.println("Days Late: "+dayslate);
            System.out.printf("Fees: %.2f%n", fees);
        
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String author = sc.nextLine();
        int dayslate = sc.nextInt();
        Fantacy f = new Fantacy(name,author,dayslate);
        f.calculateFees();
}
}
