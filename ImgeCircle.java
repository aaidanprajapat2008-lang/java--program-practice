
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ImgeCircle extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawOval(100, 100, 100, 100);
        g.setColor(Color.green);
        g.fillOval(100, 100, 100, 100);
        g.drawLine(100, 100, 200, 200);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Circle");
        ImgeCircle panel = new ImgeCircle();
        frame.add(panel);
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
}
