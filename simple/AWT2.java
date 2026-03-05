import java.awt.*;
import java.awt.event.*;

public class AWT2 {
    public static void main(String args[]) {
        new MyFrame();
    }
}

class MyFrame extends Frame {
    MyFrame() {
        super("Sample Frame");
        setSize(400, 300);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setLayout(null);

        Label lbl = new Label("Sample Label", Label.CENTER);
        lbl.setBounds(50, 50, 200, 30);
        add(lbl);

        TextField t1 = new TextField("This is some text");
        t1.setBounds(50, 100, 200, 30);
        t1.setEditable(false); // make it read-only
        add(t1);

        setVisible(true);
    }
}