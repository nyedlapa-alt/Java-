public class greetuser {
    public static void main(String[]args){
        if (args.length<2){
            System.out.println("please enter the name and age");
        }
        else{
            String name=args[0];
            int age=Integer.parseInt(args[1]);
            System.out.println("hello"+name+"your age is"+age);
        }
    }
}
