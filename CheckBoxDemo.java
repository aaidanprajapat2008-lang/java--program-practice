
import java.awt.Checkbox;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class CheckBoxDemo implements ItemListener {

    private Checkbox cbJava, cbPython, cbCPlusPlus;
    private Label messagLabel;
    private String text = "";

    public CheckBoxDemo() {
        Frame frame = new Frame("AWT checkBox");
        Font font = new Font("SansSerif", Font.BOLD, 12);

        cbJava = new Checkbox("Java");
        cbPython = new Checkbox("Python");
        cbCPlusPlus = new Checkbox("C++");
        messagLabel = new Label();

        cbCPlusPlus.setBounds(10, 40, 160, 30);
        cbJava.setBounds(10, 80, 160, 30);
        cbPython.setBounds(10, 120, 160, 30);
        messagLabel.setBounds(10, 160, 160, 100);

        cbCPlusPlus.setFont(font);
        cbJava.setFont(font);
        cbPython.setFont(font);
        frame.add(cbJava);
        frame.add(cbPython);
        frame.add(cbCPlusPlus);
        frame.add(messagLabel);

        cbJava.addItemListener(this);
        cbPython.addItemListener(this);
        cbCPlusPlus.addItemListener(this);
        frame.setSize(400, 350);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new CheckBoxDemo();

    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        text = "";
        text += "Languages:";
        text += "Java:" + cbJava.getState();
        text += "Python:" + cbPython.getState();
        text += "C++:" + cbCPlusPlus.getState();
        messagLabel.setText(text);
    }
}
