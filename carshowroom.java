class car {
    String name;
    String model;
    int price;
    car(){
        name="unkown";
        model="unkown";
        price=0;    
    }
    car(String n ,String m,int p){
        name=n;
        model=m;
        price=p;
    }
    void display(){
        System.out.println("name:"+name);
        System.out.println("model:"+model);
        System.out.println("price:"+price); 
    }
}

public class carshowroom {
    public static void main(String[]args){
        car c1= new car();
        c1.display();
        car c2 = new car("telsa","model69",6900000);
        c2.display();
    }
}
    

