import java.io.Serializable;

interface Borrowable {
boolean isavailable();
void setavailable(boolean available);
}
//------------------------------------------------------
interface Searchable{
boolean matches(String keyword);

}
//-------------------------------------------------------
enum ItemType {Book,Magazine,UsbDrive}
//-------------------------------------------------------

abstract class LibraryItem implements Borrowable, Searchable, Serializable{
int id;
String title;
boolean available=true;
double pricetoday;
//constructor
public LibraryItem(){}
public LibraryItem(int id,String title ,double price)
{this.id=id;
this.title=title;
this.pricetoday=price;
}

//abstract methods
abstract ItemType gettype();
abstract int getloandays();
abstract double calcfine(int latedays);
abstract double getfinalprice();
//normal methods
public void setavailable(boolean available){
this.available=available;
}
public boolean isavailable(){return available;}
public void settitle(String title){
    this.title=title;
}
public String gettitle(){return title;}
public int getid(){return id;}
public boolean matches(String keyword){
return title.toLowerCase().contains(keyword.toLowerCase());
}
public String tostring(){
    return id+" "+title;
}
} 
//-------------------------------------------------------

class Book extends LibraryItem{
public Book(){}
public Book(int id,String title,double price){
    super(id, title,price);
}

public ItemType gettype(){
    return ItemType.Book;
}
public int getloandays(){
return 14;
}
public double calcfine(int latedays){
return latedays*20;
} 
public double getfinalprice(){
    return getloandays()*15;
}
}
//-------------------------------------------------------

class Magazine extends LibraryItem{
public Magazine(){}
public Magazine(int id,String title,double price){
super(id, title,price);
}

public ItemType gettype(){
    return ItemType.Magazine;
}
public int getloandays(){
return 7;
}
public double calcfine(int latedays){
    return latedays*20;
}
public double getfinalprice(){
    return getloandays()*20;
}
}
//-------------------------------------------------------

class UsbDrive extends LibraryItem{
public UsbDrive(){}
public UsbDrive(int id,String title,double price){
super(id, title,price);
}

public ItemType gettype(){
    return ItemType.UsbDrive;
}
public int getloandays(){
    return 3;
}
public double calcfine(int latedays){
    return latedays*20;
}
public double getfinalprice(){
    return getloandays()*25;
}
}

public class Main { 
    public static void main(String[] args) {

        // Create Objects
        Book b = new Book(1, "Java Programming", 200);
        Magazine m = new Magazine(2, "Science Magazine", 100);
        UsbDrive u = new UsbDrive(3, "Kingston USB", 500);

        // Test Book
        System.out.println("===== BOOK =====");
        System.out.println("ID: " + b.getid());
        System.out.println("Title: " + b.gettitle());
        System.out.println("Type: " + b.gettype());
        System.out.println("Loan Days: " + b.getloandays());
        System.out.println("Fine: " + b.calcfine(3));
        System.out.println("Final Price: " + b.getfinalprice());
        System.out.println("Available: " + b.isavailable());

        b.setavailable(false);
        System.out.println("Available After Borrowing: " + b.isavailable());

        b.settitle("Java OOP");
        System.out.println("New Title: " + b.gettitle());

        System.out.println("Search Java: " + b.matches("Java"));
        System.out.println("String: " + b.tostring());


        // Test Magazine
        System.out.println("\n===== MAGAZINE =====");
        System.out.println("ID: " + m.getid());
        System.out.println("Title: " + m.gettitle());
        System.out.println("Type: " + m.gettype());
        System.out.println("Loan Days: " + m.getloandays());
        System.out.println("Fine: " + m.calcfine(2));
        System.out.println("Final Price: " + m.getfinalprice());
        System.out.println("Available: " + m.isavailable());

        m.setavailable(false);
        System.out.println("Available After Borrowing: " + m.isavailable());

        System.out.println("Search Science: " + m.matches("Science"));
        System.out.println("String: " + m.tostring());


        // Test USB Drive
        System.out.println("\n===== USB DRIVE =====");
        System.out.println("ID: " + u.getid());
        System.out.println("Title: " + u.gettitle());
        System.out.println("Type: " + u.gettype());
        System.out.println("Loan Days: " + u.getloandays());
        System.out.println("Fine: " + u.calcfine(4));
        System.out.println("Final Price: " + u.getfinalprice());
        System.out.println("Available: " + u.isavailable());

        u.setavailable(false);
        System.out.println("Available After Borrowing: " + u.isavailable());

        System.out.println("Search Kingston: " + u.matches("Kingston"));
        System.out.println("String: " + u.tostring());
    }
}

