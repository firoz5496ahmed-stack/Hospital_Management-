package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminLogin extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel nameLabel, passLabel;
    JTextField namefld;
    JPasswordField passfld;
    JButton loginbtn, backbtn;

    AdminLogin()
    {
        super("Admin Login");
        this.setSize(1010, 555);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Username Label
        nameLabel = new JLabel("Username:");
        nameLabel.setFont(new Font("Serif", Font.BOLD, 20));
        nameLabel.setBounds(280, 265, 100, 35);
        panel.add(nameLabel);

        // Username Field
        namefld = new JTextField();
        namefld.setFont(new Font("Comic Sans MS", Font.PLAIN, 25));
        namefld.setBounds(380, 265, 232, 35);
        namefld.setForeground(Color.BLACK);
        panel.add(namefld);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Serif", Font.BOLD, 20));
        passLabel.setBounds(280, 338, 100, 35);
        panel.add(passLabel);

        // Password Field
        passfld = new JPasswordField();
        passfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        passfld.setBounds(380, 338, 232, 35);
        passfld.setForeground(Color.BLACK);
        passfld.setEchoChar('*');
        panel.add(passfld);

        // Login Button
        loginbtn = new JButton("Login");
        loginbtn.setFont(new Font("Serif", Font.BOLD, 20));
        loginbtn.setBounds(700, 338, 100, 35);
        loginbtn.addActionListener(this);
        panel.add(loginbtn);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Serif", Font.BOLD, 20));
        backbtn.setBounds(850, 465, 100, 35);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        String s1 = namefld.getText();
        String s2 = new String(passfld.getPassword());

        if (ae.getSource() == backbtn)
        {
            form1 f = new form1();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == loginbtn)
        {
            if (s1.isEmpty() || s2.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "Fill up all fields first");
            }
            else if (s1.equals("admin") && s2.equals("admin"))
            {
                AdminPage a1 = new AdminPage();
                a1.setVisible(true);
                this.setVisible(false);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Incorrect Username or Password");
            }
        }
    }

    public static void main(String[] args)
    {
        AdminLogin al = new AdminLogin();
        al.setVisible(true);
    }
}
