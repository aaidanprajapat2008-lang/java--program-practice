<<<<<<< HEAD
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

 class LoginPage extends JFrame implements ActionListener {
    JLabel lblUser, lblPass, lblMsg;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin, btnClear;
    JCheckBox chkShow;

    LoginPage() {
        setTitle("Login");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lblUser = new JLabel("Username:");
        lblPass = new JLabel("Password:");
        lblMsg  = new JLabel("");
        txtUser = new JTextField();
        txtPass = new JPasswordField();
        chkShow = new JCheckBox("Show password");
        btnLogin = new JButton("Login");
        btnClear = new JButton("Clear");

        add(lblUser);
        add(txtUser);
        add(lblPass);
         add(txtPass);
        add(new JLabel());
         add(chkShow);
        add(btnLogin); 
        add(btnClear);
        add(lblMsg);

        btnLogin.addActionListener(this);
        btnClear.addActionListener(this);
        chkShow.addItemListener(e ->
            txtPass.setEchoChar(chkShow.isSelected() ? (char) 0 : '*'));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String u = txtUser.getText();
            String p = new String(txtPass.getPassword());
            if (u.equals("admin") && p.equals("1234"))
                JOptionPane.showMessageDialog(this, "Login successful!");
            else
                lblMsg.setText("Invalid credentials");
        } else {
            txtUser.setText("");
            txtPass.setText("");
            lblMsg.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
=======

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
>>>>>>> 5aa7c8e5383c4f91cb99df39c0a2f5f9cdcf509c
