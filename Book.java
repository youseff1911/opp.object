package model;

public class Book extends LibraryItem {
    public Book() {}
    public Book(int id, String title, double price) {
        super(id, title, price);
    }

    public ItemType gettype() { return ItemType.Book; }
    public int getloandays() { return 14; }
    public double calcfine(int latedays) { return latedays * 20; }
    public double getfinalprice() { return getloandays() * 15; }
}

