package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.*;

public class MembersPanel extends JPanel {

    public MembersPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        //هنا عملت جدول محطوط فيه اسم واد و ونوع والكتاب المستعار
        String[] cols = {"ID", "Name", "Type", "Borrow Limit"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        //عملت انه هنا يعمل لوب علي الاعضاء لو كان معلم يكب معلم ولو طالب يكتب طالب
        for (Member m : Main.membersList) {
            String type = "Teacher";
            if (m instanceof Student) {
                type = "Student";
            }
            model.addRow(new Object[]{m.getId(), m.getName(), type, m.getBorrowLimit()});
        }
        table.setRowHeight(30); // بيكبر ارتفاع الصفوف عشان الكلام ميبقاش لازق
        table.setFont(new Font("Arial", Font.PLAIN, 14)); // بيكبر خط البيانات
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14)); // بيخلي عناوين الجدول تقيلة وواضحة


        // هنا عملت زرار ياخد محتوي للاد وكمان للاسم وعملت زي list يختار انه معلم ولا طالب
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField idField = new JTextField(6);
        JTextField nameField = new JTextField(12);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Student", "Teacher"});
        //عملت زرار اضافه وحدف
        JButton addBtn = new JButton("Add");
        JButton delBtn = new JButton("Delete");

        // تلوين زرار الإضافة والحذف زي باقي الشاشات
        addBtn.setBackground(new Color(40, 167, 69));
        addBtn.setForeground(Color.WHITE);
        addBtn.setOpaque(true);
        addBtn.setBorderPainted(false);

        delBtn.setBackground(new Color(220, 53, 69));
        delBtn.setForeground(Color.WHITE);
        delBtn.setOpaque(true);
        delBtn.setBorderPainted(false);

        bottom.add(new JLabel("ID:"));
        bottom.add(idField);
        bottom.add(new JLabel("Name:"));
        bottom.add(nameField);
        bottom.add(new JLabel("Type:"));
        bottom.add(typeBox);
        bottom.add(addBtn);
        bottom.add(delBtn);
        add(bottom, BorderLayout.SOUTH);

        // 3. تشغيل زرار الإضافة (Add)
        addBtn.addActionListener(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            String type = (String) typeBox.getSelectedItem();

            Member m;
            if (type.equals("Student")) {
                m = new Student(id, name);
            } else {
                m = new Teacher(id, name);
            }

            Main.membersList.add(m); // حفظ في قائمة صحابك
            model.addRow(new Object[]{m.getId(), m.getName(), type, m.getBorrowLimit()}); // عرض في الجدول

            idField.setText("");
            nameField.setText("");
        });

        // 4. تشغيل زرار الحذف (Delete)
        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                Main.membersList.remove(row);
                model.removeRow(row);
            }
        });
    }
}
