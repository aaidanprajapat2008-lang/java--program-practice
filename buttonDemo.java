
import java.awt.*;
import javax.swing.*;

public class buttonDemo {

    public buttonDemo() {
        Frame frame = new Frame("awt fream and button");

        JButton button = new JButton("Button");
        button.setBounds(30, 50, 150, 50);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        frame.add(button);
        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);

    }

    public static void main(String[] args) {
        new buttonDemo();

    }
}
