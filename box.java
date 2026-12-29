public class box {
    int a;
    int b;
    void main(box x){
        int temp = x.a;
        x.a=x.b;
        x.b=temp;
    }
    public static void main(String[]args){
        box b1=new box();
        b1.a=12;
        b1.b=13;
        b1.main(b1);
        System.out.println(b1.a);
        System.out.println(b1.b);
    }

}
