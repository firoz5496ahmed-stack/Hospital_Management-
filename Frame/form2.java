package Frame;

import javax.swing.*;
import Classes.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class form2 extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel emailLabel, passLabel;
    JTextField emailfld;
    JPasswordField passfld;
    JButton backbtn, loginbtn, signupbtn;

    form2()
    {
        super("Login or Sign Up");
        this.setSize(1000, 580);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Email Label
        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Serif", Font.BOLD, 20));
        emailLabel.setBounds(275, 218, 100, 24);
        panel.add(emailLabel);

        // Email Field
        emailfld = new JTextField();
        emailfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        emailfld.setBounds(375, 218, 231, 24);
        panel.add(emailfld);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Serif", Font.BOLD, 20));
        passLabel.setBounds(275, 291, 100, 24);
        panel.add(passLabel);

        // Password Field
        passfld = new JPasswordField();
        passfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        passfld.setBounds(375, 291, 231, 24);
        passfld.setEchoChar('*');
        panel.add(passfld);

        // Login Button
        loginbtn = new JButton("Login");
        loginbtn.setFont(new Font("Serif", Font.BOLD, 20));
        loginbtn.setBounds(450, 430, 102, 32);
        loginbtn.addActionListener(this);
        panel.add(loginbtn);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Serif", Font.BOLD, 20));
        backbtn.setBounds(270, 430, 102, 32);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        // Signup Button
        signupbtn = new JButton("Sign Up");
        signupbtn.setFont(new Font("Serif", Font.BOLD, 20));
        signupbtn.setBounds(620, 430, 102, 32);
        signupbtn.addActionListener(this);
        panel.add(signupbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        String s1 = emailfld.getText();
        String s2 = new String(passfld.getPassword());

        Account acc = new Account();

        if (ae.getSource() == signupbtn)
        {
            form3 f = new form3();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == backbtn)
        {
            form1 f = new form1();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == loginbtn)
        {
            if (s1.isEmpty() || s2.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "Fill Up All Fields First");
            }
            else if (acc.checkAccount(s1, s2))
            {
                JOptionPane.showMessageDialog(this, "Login Successful");
                writeToFile(s1);
                form4 f = new form4();
                f.setVisible(true);
                this.setVisible(false);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Incorrect Email or Password");
            }
        }
    }

    public void writeToFile(String email)
    {
        try
        {
            FileWriter fw = new FileWriter(".\\Datas\\loggedInUser.txt");
            fw.write(email);
            fw.close();
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "File Write Error");
        }
    }

    public static void main(String[] args)
    {
        form2 f2 = new form2();
        f2.setVisible(true);
    }
}
