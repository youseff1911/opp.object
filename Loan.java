package model;
import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {
    private Member member;
    private LibraryItem item;
    private LocalDate borrowDate; // تم تصحيح LocalData إلى LocalDate

    public Loan(Member member, LibraryItem item) {
        this.item = item;
        this.member = member;
        this.borrowDate = LocalDate.now();
    }

    public Member getMember() { return member; }
    public LibraryItem getItem() { return item; }

    public LocalDate getDueDate() {
        return borrowDate.plusDays(item.getloandays()); // تم مطابقة اسم الدالة
    }
}
