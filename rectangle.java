public class rectangle {
    int length;
    int width;
    void setrectangle(rectangle r){
        r.length=12*2;
        r.width=13*2;
    }
    public static void main(String[]args){
        rectangle r1 = new rectangle();
        r1.length=12;
        r1.width=13;
        System.out.println(r1.length);
        System.out.println(r1.width);
        r1.setrectangle(r1);
        System.out.println(r1.length);
        System.out.println(r1.width);
    }
}
