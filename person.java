import java.util.*;
class person{
    String name;
    person(String n){
        name=n ;
       }
}
class FitnessEnthusiast extends person{
    double durtion;
    double caloriesBuredRate;
    FitnessEnthusiast(String n,double durtion,double caloriesBuredRate){
        super(n);
        this.durtion=durtion;
        this. caloriesBuredRate=caloriesBuredRate;
    }
    void calculateCaloriesBurned(){
        double caloriesBured= durtion*caloriesBuredRate;
        System.out.println("Name: "+name);
        System.out.println("Duration: "+durtion);
        System.out.println("Calories Burned Rate: "+caloriesBuredRate);
        System.out.println("Calories Burned: "+caloriesBured);
}
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    double durtion = sc.nextDouble();
    double caloriesBuredRate = sc.nextDouble();
    FitnessEnthusiast fe = new FitnessEnthusiast(name,durtion,caloriesBuredRate);
    fe.calculateCaloriesBurned();   
}
}
