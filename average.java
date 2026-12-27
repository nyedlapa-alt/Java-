public class average {
    public static void main(String[]args){
        if (args.length==0){
            System.out.println("print the aruguments");
        }
        else{
            double sum=0;
            for(int i =0;i<args.length;i++){
                double num=Double.parseDouble(args[i]);
                sum=sum+num;
            }
            double average=sum/args.length;
            System.out.println("Average = " + average);
        }
    }
}
