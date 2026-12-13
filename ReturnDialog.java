package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.*;

public class ReturnDialog extends JDialog {

    public ReturnDialog(int row, DefaultTableModel model) {
        setTitle("ReturnDialog");
        setSize(320, 260);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 5, 5)); // هنا عملت اربع صفوف تحت بعض وضفت انه اي زياده تضيف في loan
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        Loan l = Main.loansList.get(row);

        add(new JLabel("Member: " + l.getMember().getName()));
        add(new JLabel("Item: " + l.getItem().gettitle()));
        add(new JLabel("Due date: " + l.getDueDate()));
        
        JTextField lateDaysField = new JTextField("0");
        add(new JLabel("Late Days:"));
        add(lateDaysField);

        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setBackground(new Color(40, 167, 69));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setOpaque(true);
        confirmBtn.setBorderPainted(false);
        add(confirmBtn);
        

        //هنا عملت زار للتاكيد علي عمليه event
        confirmBtn.addActionListener(e -> {
            int days = Integer.parseInt(lateDaysField.getText());
            double fine = l.getItem().calcfine(days);
            double finalFine = l.getMember().applyDiscount(fine);
            JOptionPane.showMessageDialog(this, "Fine: " + finalFine);

            l.getItem().setavailable(true);
            Main.loansList.remove(row);
            model.removeRow(row);
            dispose(); // بيقفل الشاشة الصغيرة
        });
    }
}
