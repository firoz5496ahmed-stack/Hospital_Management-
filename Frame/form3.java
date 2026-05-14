package Frame;

import javax.swing.*;
import Classes.*;
import java.awt.*;
import java.awt.event.*;

public class form3 extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel nameLabel, emailLabel, addressLabel, mobileLabel, passLabel;
    JTextField namefld, emailfld, mobilefld, addressfld;
    JPasswordField passfld;
    JButton backbtn, registerbtn;

    form3()
    {
        super("Register Your Info");
        this.setSize(1010, 580);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Name Label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Serif", Font.BOLD, 18));
        nameLabel.setBounds(200, 163, 150, 29);
        panel.add(nameLabel);

        // Name Field
        namefld = new JTextField();
        namefld.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        namefld.setBounds(355, 163, 280, 29);
        panel.add(namefld);

        // Email Label
        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Serif", Font.BOLD, 18));
        emailLabel.setBounds(200, 217, 150, 29);
        panel.add(emailLabel);

        // Email Field
        emailfld = new JTextField();
        emailfld.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        emailfld.setBounds(355, 217, 280, 29);
        panel.add(emailfld);

        // Address Label
        addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Serif", Font.BOLD, 18));
        addressLabel.setBounds(200, 275, 150, 29);
        panel.add(addressLabel);

        // Address Field
        addressfld = new JTextField();
        addressfld.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        addressfld.setBounds(355, 275, 280, 29);
        panel.add(addressfld);

        // Mobile Label
        mobileLabel = new JLabel("Mobile:");
        mobileLabel.setFont(new Font("Serif", Font.BOLD, 18));
        mobileLabel.setBounds(200, 334, 150, 29);
        panel.add(mobileLabel);

        // Mobile Field
        mobilefld = new JTextField();
        mobilefld.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        mobilefld.setBounds(355, 334, 280, 29);
        panel.add(mobilefld);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Serif", Font.BOLD, 18));
        passLabel.setBounds(200, 389, 150, 29);
        panel.add(passLabel);

        // Password Field
        passfld = new JPasswordField();
        passfld.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        passfld.setBounds(355, 389, 280, 29);
        passfld.setEchoChar('*');
        panel.add(passfld);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Serif", Font.BOLD, 20));
        backbtn.setBounds(200, 455, 102, 32);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        // Register Button
        registerbtn = new JButton("Register");
        registerbtn.setFont(new Font("Serif", Font.BOLD, 20));
        registerbtn.setBounds(560, 455, 102, 32);
        registerbtn.addActionListener(this);
        panel.add(registerbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        String s1 = namefld.getText();
        String s2 = mobilefld.getText();
        String s3 = emailfld.getText();
        String s4 = new String(passfld.getPassword());

        if (ae.getSource() == backbtn)
        {
            form2 f = new form2();
            this.setVisible(false);
            f.setVisible(true);
        }
        else if (ae.getSource() == registerbtn)
        {
            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "Fill up all fields first");
            }
            else if (s2.length() != 11)
            {
                JOptionPane.showMessageDialog(this, "Input a valid Mobile number");
            }
            else if (s4.length() < 6)
            {
                JOptionPane.showMessageDialog(this, "Password must contain minimum 6 characters");
            }
            else if (!isValidName(s1))
            {
                JOptionPane.showMessageDialog(this, "Name should contain only alphabets");
            }
            else if (!isValidAddress(addressfld.getText()))
            {
                JOptionPane.showMessageDialog(this, "Address should contain only alphabets and spaces");
            }
            else
            {
                Account acc = new Account(s1, s2, s3, s4);
                try {
                    acc.addAccount();
                } catch (InvalidDataException e) {
                    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                    e.printStackTrace();
                }
                JOptionPane.showMessageDialog(this, "Registration Successful");
                form2 f = new form2();
                f.setVisible(true);
                this.setVisible(false);
            }
        }
    }

    private boolean isValidName(String name)
    {
        return name.matches("[a-zA-Z ]+");
    }

    private boolean isValidAddress(String address)
    {
        return address.matches("[a-zA-Z ]+");
    }

    public static void main(String[] args)
    {
        form3 f3 = new form3();
        f3.setVisible(true);
    }
}
