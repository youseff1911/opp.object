package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.*;

public class AddItemDialog extends JDialog {

    public AddItemDialog(DefaultTableModel model) {
        setTitle("AddItemDialog");
        setSize(300, 200);
        setLayout(new GridLayout(4, 2)); 
         setLocationRelativeTo(null); 
        setLayout(new GridLayout(4, 2, 10, 10)); 



        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JComboBox<ItemType> typeBox = new JComboBox<>(ItemType.values());
        JButton saveBtn = new JButton("Save");

        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Title:"));
        add(titleField);
        add(new JLabel("Type:"));
        add(typeBox);
        add(saveBtn);

      
        saveBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            String title = titleField.getText();
            ItemType type = (ItemType) typeBox.getSelectedItem();

            LibraryItem item = new Book(id, title, 100);
            if (type == ItemType.Magazine) item = new Magazine(id, title, 100);
            if (type == ItemType.UsbDrive) item = new UsbDrive(id, title, 100);

            Main.itemsList.add(item);
            model.addRow(new Object[]{item.getid(), item.gettitle(), item.gettype(), item.isavailable()});
            dispose(); 
        });
    }
}

