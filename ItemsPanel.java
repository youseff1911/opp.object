package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.*;

public class ItemsPanel extends JPanel {

    public ItemsPanel() {
         
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // هنا عملت بانل فيها حقل للبحث وزرار للبحث
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        top.add(searchField);
        top.add(searchButton);
        add(top, BorderLayout.NORTH);

        JPanel Bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton Add = new JButton("Add");
        JButton Edi = new JButton("Edit");
        JButton Del = new JButton("Delete");

        // نقلنا الألوان هنا بره الزراير عشان تظهر أول ما البرنامج يفتح
        Add.setBackground(new Color(40, 167, 69)); // لون أخضر شيك
        Add.setForeground(Color.WHITE);            // خط أبيض
        Add.setOpaque(true);
        Add.setBorderPainted(false);

        Edi.setBackground(new Color(220, 53, 69)); // لون أحمر هادي
        Edi.setForeground(Color.WHITE);
        Edi.setOpaque(true);
        Edi.setBorderPainted(false);

        Del.setBackground(new Color(220, 53, 69)); 
        Del.setForeground(Color.WHITE);
        Del.setOpaque(true);
        Del.setBorderPainted(false);

        Bottom.add(Add);
        Bottom.add(Edi);
        Bottom.add(Del);
        add(Bottom, BorderLayout.SOUTH);

        // هنا عملت جدول فيها اعمده وصفوف للعناصر items
        String[] cols = {"ID", "Title", "Type", "Available"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        // هنا عملت سحب للمفات والبيانات من فولدر مودل كلاس مكتبه
        for (LibraryItem item : Main.itemsList) {
            model.addRow(new Object[]{item.getid(), item.gettitle(), item.gettype(), item.isavailable()});
        }
        table.setRowHeight(30); // بيكبر ارتفاع الصفوف عشان الكلام ميبقاش لازق
        table.setFont(new Font("Arial", Font.PLAIN, 14)); // بيكبر خط البيانات
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14)); // بيخلي عناوين الجدول تقيلة وواضحة

        // هنا عملت زرار للبحث من خلال event طريقه ثالثه
        searchButton.addActionListener(e -> {
            String word = searchField.getText();
            model.setRowCount(0);

            for (LibraryItem item : Main.itemsList) {
                if (item.matches(word)) {
                    model.addRow(new Object[]{item.getid(), item.gettitle(), item.gettype(), item.isavailable()});
                }
            }
        }); 

        // تشغيل زرار الإضافة (Add)
       /* Add.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("اكتب الرقم ID:"));
            String title = JOptionPane.showInputDialog("اكتب الاسم Title:");
            Book b = new Book(id, title, 100);
            Main.itemsList.add(b);
     
        });*/

        // هنا عملت تعديل علي زرار addيخش علي dialaog
        Add.addActionListener(e -> {
            new AddItemDialog(model).setVisible(true);
        });

        // تشغيل زرار التعديل (Edit)
        Edi.addActionListener(e -> {
            int row = table.getSelectedRow();
            String newTitle = JOptionPane.showInputDialog("اكتب الاسم الجديد:");
            Main.itemsList.get(row).settitle(newTitle);
            model.setValueAt(newTitle, row, 1);
        });

        // تشغيل زرار الحذف (Delete)
        Del.addActionListener(e -> {
            int row = table.getSelectedRow();
            Main.itemsList.remove(row);
            model.removeRow(row);
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
