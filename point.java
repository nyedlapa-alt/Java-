public class point {
    int x = 0;
    int y = 0;
    void setpoint(point p){
        p.x=12;
        p.y=13;
    }
    public static void main (String[]args){
        point s = new point();
        s.setpoint(s);
        System.out.println(s.x);
        System.out.println(s.y);
    }
}
