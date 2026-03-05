import java.awt.*;
import java.awt.event.*;

public class ListBox20 {
    public static void main(String args[]) {
        new MyFrame();
    }
}

class MyFrame extends Frame implements ActionListener {
    List lst;
    Button btn;

    MyFrame() {
        super("Simple List Example");
        setSize(400, 300);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setLayout(null);

        lst = new List();
        lst.setBounds(30, 50, 150, 150);
        lst.setMultipleMode(true);
        lst.add("Apple");
        lst.add("Banana");
        lst.add("Cherry");
        lst.add("Date");
        add(lst);

        btn = new Button("Show Selection");
        btn.setBounds(200, 50, 120, 30);
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String[] items = lst.getSelectedItems();
        System.out.println("Selected Items (" + items.length + "):");
        for (String item : items) {
            System.out.println(item);
        }
    }
}