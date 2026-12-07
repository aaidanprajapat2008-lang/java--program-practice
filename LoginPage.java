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