import java.util.*;
class dinesh{
    Scanner sc = new Scanner(System.in);
    double durtion= sc.nextDouble();
    double speed= sc.nextDouble();
}
class fitness extends dinesh{
    void calculateCaloriesBurened(){
        double caloriesBurned=Math.round(7*(durtion/60)*3.5*(speed/3.0));
        System.out.printf("duration:"+ durtion);
        System.out.printf("speed:"+ speed);
        System.out.printf("calories burned:" +caloriesBurned);
    }
    public static void main(String[]args){
        fitness f = new fitness();
        f.calculateCaloriesBurened();
    }
}
