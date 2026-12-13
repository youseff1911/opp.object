package model;
import java.util.ArrayList;

public class Main {
    public static ArrayList<LibraryItem> itemsList = new ArrayList<>();
    public static ArrayList<Member> membersList = new ArrayList<>();
    public static ArrayList<Loan> loansList = new ArrayList<>();

    static {
        itemsList.add(new Book(1, "Java Programming", 200));
        itemsList.add(new Magazine(2, "Science Magazine", 100));
        itemsList.add(new UsbDrive(3, "Kingston USB", 500));


        membersList.add(new Student("S1", "Youssef Mohamed"));
        membersList.add(new Teacher("T1", "Dr. Ahmed"));
     membersList.add(new Student("B2", "Youseff farag"));

    }

    public static void main(String[] args) {}
}
