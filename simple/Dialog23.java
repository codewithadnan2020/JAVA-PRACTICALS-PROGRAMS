import java.awt.*;
import java.awt.event.*;

// Main Frame class
class DialogFrame extends Frame implements ActionListener {
    Button openDialog;

    DialogFrame() {
        setTitle("Dialog Demo");
        setSize(300, 200);
        setLayout(new FlowLayout());
        openDialog = new Button("Open Dialog");
        add(openDialog);
        openDialog.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        Dialog d = new Dialog(this, "Sample Dialog", true);
        d.setLayout(new FlowLayout());
        d.setSize(200, 150);
        d.add(new Label("This is a Dialog Box"));
        Button close = new Button("Close");
        close.addActionListener(e -> d.dispose());
        d.add(close);
        d.setVisible(true);
    }
}

// Main class
public class Dialog23 {
    public static void main(String[] args) {
        new DialogFrame();
    }
}