public class capitalletter {
    public static void main (String[]args){
        if(args.length==0){
            System.out.println("plz enter the arguments");
        }
        else{
            for (int i=0;i<args.length;i++){
               if (Character.isUpperCase(args[i].charAt(0))){
                System.out.println("capital letter is:"+args[i]);

            }
        }
    }
  }  
}