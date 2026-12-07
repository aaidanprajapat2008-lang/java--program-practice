
import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Frame;
import java.awt.Graphics;

public class AwtMakingCanvas {

    class AwtCanvas extends Canvas {

        public AwtCanvas() {
            setBackground(Color.orange);
            setSize(200, 100);
        }

        public void paint(Graphics g) {
            g.setColor(Color.white);
            g.fillRect(20, 30, 150, 100);
        }

    }

    private AwtMakingCanvas() {

        Frame frame = new Frame("awt canvas");
        frame.add(new AwtCanvas());
        frame.setSize(500, 400);
        frame.setVisible(true);
        frame.setLayout(null);
        Button b = new Button("cleck me");
        b.setBounds(100, 100, 80, 30);
        frame.add(b);
    }

    public static void main(String[] args) {
        new AwtMakingCanvas();

    }

}
