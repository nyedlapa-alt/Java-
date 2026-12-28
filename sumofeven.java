public class sumofeven {
    public static void main(String[]args){
        if (args.length==0){
            System.out.println("plz enter the aruguments");
        }
        else{
            int sum=0;
            for(int i =0;i<args.length;i++){
                int num= Integer.parseInt(args[i]);
                if (num%2==0){
                    sum+=num;
                }
            }
            System.out.println("Sum of even numbers = " + sum);
        }
    }
}
