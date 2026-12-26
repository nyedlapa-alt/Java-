public class checking {
    public static void main(String[]args){
        int count=args.length;
        String s="hi";
        int found=0;
        for (int i =0;i<count;i++){
            String s1 = args[i];
            if(s1.equals(s))
            {
                found=1;
                break;
            }
        }
        if(found==1){
            System.out.println("duplicate found");
        }
        else{
            System.out.println("no duplicate found");
        }
    }
}
