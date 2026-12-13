package model;

public class Student extends Member {
    public Student(String id, String name) { super(id, name); }
    @Override public int getBorrowLimit() { return 4; }
    @Override public double applyDiscount(double fine) { return fine; }
}

