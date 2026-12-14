class Movie {
    String title;
    int number;
    int price;

Movie(String t, int n, int p){
    title=t;
    number=n;
    price=p;
}
void diplay(){
    System.out.println("title:"+title);
    System.out.println("number:"+number);
    System.out.println("price:"+price);
}
}
public class movietickets{
    public static void main(String[]args){
        Movie m1= new Movie("spider man",23,699);
        m1.diplay();
    }
}