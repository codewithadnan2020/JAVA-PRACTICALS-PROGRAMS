// Program 15
import java.awt.*;
import java.awt.event.*;

// Dialog class
class SampleDialog extends Dialog implements ActionListener {
    SampleDialog(Frame parent, String title) {
        super(parent, title, true); // modal dialog
        setLayout(new FlowLayout());
        setSize(300, 200);
        add(new Label("This is a Dialog Box"));
        Button btn = new Button("Close");
        add(btn);
        btn.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {
        dispose();
    }
}

// Main Frame class
class DialogFrame extends Frame implements ActionListener {
    Button openDialog;

    DialogFrame() {
        setTitle("Dialog Box Demo");
        setSize(400, 300);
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
        SampleDialog d = new SampleDialog(this,
                "Sample Dialog");
        d.setVisible(true);
    }
}

// Main class
public class Dialog23 {
    public static void main(String[] args) {
        new DialogFrame();
    }
}