package Frame;

import javax.swing.*;

import Classes.Account;
import Classes.DoctorAccount;

import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;

public class DoctorLogin extends JFrame implements ActionListener {
    JPanel panel;
    JLabel titleLabel, nameLabel, passLabel;
    JTextField namefld;
    JPasswordField passfld;
    JButton loginbtn, backbtn;

    DoctorLogin() {
        super("Doctor Login");
        this.setSize(500, 350);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(0xDDEEFF));

        titleLabel = new JLabel("Doctor Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setBounds(150, 20, 200, 50);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);

        nameLabel = new JLabel("Username:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        nameLabel.setBounds(50, 100, 100, 25);
        panel.add(nameLabel);

        namefld = new JTextField();
        namefld.setFont(new Font("Arial", Font.PLAIN, 18));
        namefld.setBounds(160, 100, 200, 30);
        panel.add(namefld);

        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passLabel.setBounds(50, 150, 100, 25);
        panel.add(passLabel);

        passfld = new JPasswordField();
        passfld.setFont(new Font("Arial", Font.PLAIN, 18));
        passfld.setBounds(160, 150, 200, 30);
        passfld.setEchoChar('*');
        panel.add(passfld);

        loginbtn = new JButton("Login");
        loginbtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginbtn.setBounds(160, 200, 100, 30);
        loginbtn.addActionListener(this);
        loginbtn.setBackground(new Color(0x2E8B57));
        loginbtn.setForeground(Color.WHITE);
        panel.add(loginbtn);

        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Arial", Font.BOLD, 16));
        backbtn.setBounds(270, 200, 100, 30);
        backbtn.addActionListener(this);
        backbtn.setBackground(new Color(0x8B0000));
        backbtn.setForeground(Color.WHITE);
        panel.add(backbtn);

        this.add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String s1 = namefld.getText();
        String s2 = passfld.getText();
        DoctorAccount dd = new DoctorAccount();
        if (ae.getSource() == loginbtn) {
            if(s1.isEmpty() || s2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all the fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            else if(dd.checkDoctor(s1, s2)){
                writeToFile(s1);
                DoctorPanel d = new DoctorPanel();
                d.setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == backbtn) {
            // Assuming 'form1' is another class for the previous form
            // Replace 'form1' with the actual class name
            form1 f = new form1();
            f.setVisible(true);
            this.setVisible(false);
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
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(this, "File Write Error");
		}
	}
    public static void main(String[] args) {
        DoctorLogin d = new DoctorLogin();
        d.setVisible(true);
    }
}
