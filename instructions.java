public class instructions {
    public static void main (String[]args){
        if (args.length==0){
            System.out.println("plz enter the arguments");
        }
        else{
            for(int i =0;i<args.length;i++){
                System.out.println("arguments"+(i+1)+"="+args[i]);
            }
        }
    }
}
