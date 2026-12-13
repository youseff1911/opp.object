package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.*;

public class LoansPanel extends JPanel {

    public LoansPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

       //عملت هنا جدول هيكون فيه عضو سواء كان معلم او طالب و العنصر و تاريخ استرجاع الكتاب
        String[] cols = {"Member", "Item", "Due Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        //هنا عملت لوب يلف علس كل استعاره كتاب ويضيف في كل صف عضو والاسم والعنصر و عنوانه وتغاريخه
        for (Loan l : Main.loansList) {
            model.addRow(new Object[]{l.getMember().getName(), l.getItem().gettitle(), l.getDueDate()});
        }
        table.setRowHeight(30); // بيكبر ارتفاع الصفوف عشان الكلام ميبقاش لازق
        table.setFont(new Font("Arial", Font.PLAIN, 14)); // بيكبر خط البيانات
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14)); // بيخلي عناوين الجدول تقيلة وواضحة


        //عملت هنا بانل جمعت جمعت فيهيكون في شمال وزرار الاستعاره وزرار استرجاع
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<Member> memberBox = new JComboBox<>();
        JComboBox<LibraryItem> itemBox = new JComboBox<>();
        JButton borrowBtn = new JButton("Borrow");
        JButton returnBtn = new JButton("Return");

        // تلوين الزراير
        borrowBtn.setBackground(new Color(40, 167, 69));
        borrowBtn.setForeground(Color.WHITE);
        borrowBtn.setOpaque(true);
        borrowBtn.setBorderPainted(false);

        returnBtn.setBackground(new Color(0, 123, 255));
        returnBtn.setForeground(Color.WHITE);
        returnBtn.setOpaque(true);
        returnBtn.setBorderPainted(false);

        //  القوائم بالبيانات عملت هنا مليت
        for (Member m : Main.membersList) {
            memberBox.addItem(m);
        }
        for (LibraryItem item : Main.itemsList) {
            itemBox.addItem(item);
        }

        bottom.add(new JLabel("Member:"));
        bottom.add(memberBox);
        bottom.add(new JLabel("Item:"));
        bottom.add(itemBox);
        bottom.add(borrowBtn);
        bottom.add(returnBtn);
        add(bottom, BorderLayout.SOUTH);

       //هنا عملت eventلتريحك وتشغيل الزراير 
        borrowBtn.addActionListener(e -> {
            Member m = (Member) memberBox.getSelectedItem();
            LibraryItem item = (LibraryItem) itemBox.getSelectedItem();

            if (item.isavailable()) { //هنا عملت if condition للتاكد من الكتاب موجود ولا لا
                item.setavailable(false);
                Loan l = new Loan(m, item);
                Main.loansList.add(l);
                model.addRow(new Object[]{m.getName(), item.gettitle(), l.getDueDate()});
            } else {
                JOptionPane.showMessageDialog(this, "العنصر ده مستعار بالفعل!");
            }
        });

    //عملت هنا زراير للحزف من قائمه الطلاب وحدف من الجدول
        returnBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                new ReturnDialog(row, model).setVisible(true);
            }
        });
    
    }
}
