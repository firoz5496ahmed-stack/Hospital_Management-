package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form4 extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel titleLabel;
    JButton bookbtn, infobtn, contactbtn, bmibtn, backbtn;

    public form4()
    {
        super("Diagnose Your Health Homepage");
        this.setSize(1010, 580);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Diagnose Your Health");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        titleLabel.setBounds(350, 30, 300, 40);
        panel.add(titleLabel);

        // Book Appointment Button
        bookbtn = new JButton("Book Appointment");
        bookbtn.setFont(new Font("Serif", Font.BOLD, 20));
        bookbtn.setBounds(195, 168, 270, 123);
        bookbtn.addActionListener(this);
        panel.add(bookbtn);

        // View Doctors Info Button
        infobtn = new JButton("View Doctors Info");
        infobtn.setFont(new Font("Serif", Font.BOLD, 20));
        infobtn.setBounds(540, 168, 270, 123);
        infobtn.addActionListener(this);
        panel.add(infobtn);

        // Check BMI Button
        bmibtn = new JButton("Check BMI");
        bmibtn.setFont(new Font("Serif", Font.BOLD, 20));
        bmibtn.setBounds(195, 305, 270, 123);
        bmibtn.addActionListener(this);
        panel.add(bmibtn);

        // Emergency Contact Button
        contactbtn = new JButton("Emergency Contact");
        contactbtn.setFont(new Font("Serif", Font.BOLD, 20));
        contactbtn.setBounds(540, 305, 270, 123);
        contactbtn.addActionListener(this);
        panel.add(contactbtn);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Serif", Font.BOLD, 20));
        backbtn.setBounds(145, 455, 102, 32);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == backbtn)
        {
            form2 f = new form2();
            this.setVisible(false);
            f.setVisible(true);
        }
        else if (ae.getSource() == contactbtn)
        {
            form5 f = new form5();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == bmibtn)
        {
            form6 f = new form6();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == infobtn)
        {
            form7 f = new form7();
            f.setVisible(true);
            this.setVisible(false);
        }
        else if (ae.getSource() == bookbtn)
        {
            form8 f = new form8();
            f.setVisible(true);
            this.setVisible(false);
        }
    }

    public static void main(String[] args)
    {
        form4 f = new form4();
        f.setVisible(true);
    }
}
