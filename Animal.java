 class Food{
    void display1(){
        System.out.println("eating");
    }
}
class Dog extends Food{
    void display2(){
        System.out.println("barking");
    }
}
class cat extends Food{
    void display3(){
        System.out.println("drinking milk");
    }
}
 public class Animal{
    public static void main(String[]args){
        cat c1 = new cat();
        c1.display1();
        c1.display3();
    } 
    
}
