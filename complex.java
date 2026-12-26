public class complex {
    int real;
    int imaginary;
    static int setcomplex(complex c, complex d){
        c.real=12;
        d.imaginary=13;
        return(c.real+d.imaginary);
    }
    public static void main(String[]args){
        complex c1 = new complex();
        complex c2 = new complex();
       int  result = complex.setcomplex(c1,c2);
       System.out.println(result);
    }
}

