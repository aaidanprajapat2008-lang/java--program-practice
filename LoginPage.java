
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JFrame;

public class LoginPage extends JFrame {

    JButton loginButton = new JButton("Login");

    {
        loginButton.setBounds(100, 100, 10, 10);
        loginButton.setSize(100, 40);
        loginButton.setBackground(Color.O0;gray

    
    );
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.drawRoundRect(200, 200, 300, 300, 20, 20);
        g.setColor(Color.gray);
        g.drawString("Username:", 220, 230);
        g.drawRoundRect(220, 230, 260, 30, 10, 10);
        g.drawString("Password:", 220, 280);
        g.drawRoundRect(220, 280, 260, 30, 10, 10);
        g.drawRoundRect(280, 330, 100, 40, 10, 10);
        g.drawString("Login", 310, 350);

    }

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage();
        JButton loginButton = new JButton("Login");
        loginPage.setSize(700, 700);
        loginPage.setTitle("Login Page");
        loginPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginPage.setVisible(true);
        loginPage.setResizable(false);
        loginPage.setLocationRelativeTo(null);
        loginPage.setLayout(null);
        loginPage.add(loginButton);
    }
}
