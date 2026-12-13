package model;

public class UsbDrive extends LibraryItem {
    public UsbDrive() {}
    public UsbDrive(int id, String title, double price) {
        super(id, title, price);
    }

    public ItemType gettype() { return ItemType.UsbDrive; }
    public int getloandays() { return 3; }
    public double calcfine(int latedays) { return latedays * 20; }
    public double getfinalprice() { return getloandays() * 25; }
}
