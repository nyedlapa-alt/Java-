public class maxandmin {
    public static void main(String[] args) {
        int max=Integer.parseInt(args[0]);
        int min=Integer.parseInt(args[0]);
        for(int i=1;i<args.length;i++){
            int num=Integer.parseInt(args[i]);
            if(num>max){
                max=num;
            }
            if(num<min){
                min=num;
            }
        }
        System.out.println("Maximum number is:"+max);
        System.out.println("Minimum number is:"+min);
    }
}
