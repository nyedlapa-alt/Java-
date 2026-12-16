public class sumofsqures {
    public static void main(String[]args){
        if (args.length==0){
            System.out.println("plz enter the arugument");
        }
        else{
            int sum=0;
            for(int i=0;i<args.length;i++){
                int num=Integer.parseInt(args[i]);
                sum=sum+(num*num);
            }
            System.out.println("Sum of squares = " + sum);
        }
    }
}
