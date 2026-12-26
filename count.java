public class count {
    int countvalue;

    void increment(count x){
        x.countvalue++;
    }
    public static void main(String[]args){
        count c = new count ();
        c.increment(c);
        System.out.println(c.countvalue);
        c.increment(c);
        System.out.println(c.countvalue);
        c.increment(c);
        System.out.println(c.countvalue);
    }
}
