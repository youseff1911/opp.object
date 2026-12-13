package model;



public class Magazine extends LibraryItem {
    public Magazine() {}
    public Magazine(int id, String title, double price) {
        super(id, title, price);
    }

    public ItemType gettype() { return ItemType.Magazine; }
    public int getloandays() { return 7; }
    public double calcfine(int latedays) { return latedays * 20; }
    public double getfinalprice() { return getloandays() * 20; }
}
 

