package model;
import java.io.Serializable;

public abstract class Member implements Serializable {
    private String id;
    private String name;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract int getBorrowLimit();
    public abstract double applyDiscount(double fine);
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() { return name + " - " + id; }
}

