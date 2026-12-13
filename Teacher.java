package model;

public class Teacher extends Member {
    public Teacher(String id, String name) { super(id, name); }
    @Override public int getBorrowLimit() { return 6; }
    @Override public double applyDiscount(double fine) { return fine * 0.8; }
}
