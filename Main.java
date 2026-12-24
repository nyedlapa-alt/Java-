  class StudentSystem {
    int id;
    String name;
    String course;
    StudentSystem(){
        id=0;
        name="unknown";
        course="unknown";
    }
    StudentSystem (int i,String n,String a){
        id=i;
        name=n;
        course=a;
    }
    void display(){
        System.out.println("id: "+id);
        System.out.println("name: "+name);
        System.out.println("course:"+course);

    }
    }
    class Main {
    public static void main(String[] args){
        StudentSystem s1=new StudentSystem();
         s1.display();
        StudentSystem s2= new StudentSystem (144,"vicky","dsa");
        s2.display();
    }
}

