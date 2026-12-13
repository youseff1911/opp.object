package model;

import java.io.Serializable;

interface Borrowable {
    boolean isavailable();
    void setavailable(boolean available);
}

interface Searchable {
    boolean matches(String keyword);
}

public abstract class LibraryItem implements Borrowable, Searchable, Serializable {
    int id;
    String title;
    boolean available = true;
    double pricetoday;

    public LibraryItem() {}

    public LibraryItem(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.pricetoday = price;
    }

    public abstract ItemType gettype();
    public abstract int getloandays();
    public abstract double calcfine(int latedays);
    public abstract double getfinalprice();

    public void setavailable(boolean available) { this.available = available; }
    public boolean isavailable() { return available; }
    public void settitle(String title) { this.title = title; }
    public String gettitle() { return title; }
    public int getid() { return id; }

    public boolean matches(String keyword) {
        return title.toLowerCase().contains(keyword.toLowerCase());
    }

    public String tostring() {
        return id + " " + title;
    }
}

