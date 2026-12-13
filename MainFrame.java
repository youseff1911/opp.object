

package GUI;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame() {
      
        super("Library System — ItemsPanel");  
        // انا هنا عملت ثلاث تابز كل تاب فيه بانل مختلف 
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Items", new ItemsPanel());
        tabs.addTab("Members", new MembersPanel()); 
        tabs.addTab("Loans", new LoansPanel());   
        add(tabs);




          setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        MainFrame frame = new MainFrame();
        frame.setVisible(true);
    }
}
