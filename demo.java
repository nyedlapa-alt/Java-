interface person{
    public void showdetails();
}

class student implements person{
    public void showdetails() {
        int id = 123;
        System.out.println("Student ID: " + id);
    }
}

class faculty implements person{
    public void showdetails() {
        int id = 456;
        System.out.println("Faculty ID: " + id);
    }
}


class Demo {
    public static void main(String[] args) {
        person s = new student();
        s.showdetails();
        person f = new faculty();
        f.showdetails();
    }
}

