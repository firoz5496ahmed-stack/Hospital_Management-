package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form7 extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel titleLabel, doctorLabel1, doctorLabel2, doctorLabel3, doctorLabel4, doctorLabel5, doctorLabel6;
    JButton backbtn, d1, d2, d3, d4, d5, d6;

    form7()
    {
        super("Doctors Info");
        this.setSize(1010, 560);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Doctors Information");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        titleLabel.setBounds(380, 20, 300, 40);
        panel.add(titleLabel);

        // Doctor Information Labels
        doctorLabel1 = new JLabel("Dr. Mahmudul Hasan - Cardiologist");
        doctorLabel1.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel1.setBounds(100, 100, 600, 30);
        panel.add(doctorLabel1);

        doctorLabel2 = new JLabel("Dr. Nusrat Jahan - Neurologist");
        doctorLabel2.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel2.setBounds(100, 150, 600, 30);
        panel.add(doctorLabel2);

        doctorLabel3 = new JLabel("Dr. Anisul Haque - Dermatologist");
        doctorLabel3.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel3.setBounds(100, 200, 600, 30);
        panel.add(doctorLabel3);

        doctorLabel4 = new JLabel("Dr. Shakila Akhter - Pediatrician");
        doctorLabel4.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel4.setBounds(100, 250, 600, 30);
        panel.add(doctorLabel4);

        doctorLabel5 = new JLabel("Dr. Tahmina Rahman - Gynecologist");
        doctorLabel5.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel5.setBounds(100, 300, 600, 30);
        panel.add(doctorLabel5);

        doctorLabel6 = new JLabel("Dr. Imran Hossain - Orthopedic Surgeon");
        doctorLabel6.setFont(new Font("Arial", Font.PLAIN, 20));
        doctorLabel6.setBounds(100, 350, 600, 30);
        panel.add(doctorLabel6);

        // Detail Buttons
        d1 = new JButton("Details");
        d1.setFont(new Font("Arial", Font.PLAIN, 15));
        d1.setBounds(800, 100, 96, 30);
        d1.addActionListener(this);
        panel.add(d1);

        d2 = new JButton("Details");
        d2.setFont(new Font("Arial", Font.PLAIN, 15));
        d2.setBounds(800, 150, 96, 30);
        d2.addActionListener(this);
        panel.add(d2);

        d3 = new JButton("Details");
        d3.setFont(new Font("Arial", Font.PLAIN, 15));
        d3.setBounds(800, 200, 96, 30);
        d3.addActionListener(this);
        panel.add(d3);

        d4 = new JButton("Details");
        d4.setFont(new Font("Arial", Font.PLAIN, 15));
        d4.setBounds(800, 250, 96, 30);
        d4.addActionListener(this);
        panel.add(d4);

        d5 = new JButton("Details");
        d5.setFont(new Font("Arial", Font.PLAIN, 15));
        d5.setBounds(800, 300, 96, 30);
        d5.addActionListener(this);
        panel.add(d5);

        d6 = new JButton("Details");
        d6.setFont(new Font("Arial", Font.PLAIN, 15));
        d6.setBounds(800, 350, 96, 30);
        d6.addActionListener(this);
        panel.add(d6);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Arial", Font.BOLD, 20));
        backbtn.setBounds(450, 450, 102, 32);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == backbtn)
        {
            form4 f6 = new form4();
            this.setVisible(false);
            f6.setVisible(true);
        }
        else if (ae.getSource() == d1)
        {
            doctor1 d1 = new doctor1();
            d1.setVisible(true);
        }
        else if (ae.getSource() == d2)
        {
            doctor2 d1 = new doctor2();
            d1.setVisible(true);
        }
        else if (ae.getSource() == d3)
        {
            doctor3 d1 = new doctor3();
            d1.setVisible(true);
        }
        else if (ae.getSource() == d4)
        {
            doctor4 d1 = new doctor4();
            d1.setVisible(true);
        }
        else if (ae.getSource() == d5)
        {
            doctor5 d1 = new doctor5();
            d1.setVisible(true);
        }
        else if (ae.getSource() == d6)
        {
            doctor6 d1 = new doctor6();
            d1.setVisible(true);
        }
    }

    public static void main(String args[])
    {
        form7 f = new form7();
        f.setVisible(true);
    }
}
