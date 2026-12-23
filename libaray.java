class LibararyBookManagement {
    String title ;
    String book ;
    int price ;

LibararyBookManagement (){
    title = "unknown";
    book = "unknown";
    price = 100;
}
LibararyBookManagement (String title,String book,int price){
    this.title=title;
    this.book=book;
    this.price=price;
}
void library (){
    System.out.println("the title of the book"+title);
    System.out.println("the name of the book"+book);
    System.out.println("the price of the book"+price);
}
}
class Main {
    public static void main (String[]args){
        LibararyBookManagement a1 = new LibararyBookManagement();
        a1.library();
        LibararyBookManagement a2 = new LibararyBookManagement("god","cretion",100);
        a2.library();
    }
}