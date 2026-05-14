package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form5 extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel titleLabel, contactLabel1, contactLabel2, contactLabel3, contactLabel4, contactLabel5;
    JButton backbtn;

    form5()
    {
        super("Emergency Contact");    
        this.setSize(905, 485);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Emergency Contact Numbers");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        titleLabel.setBounds(250, 30, 400, 40);
        panel.add(titleLabel);

        // Emergency Contact Numbers
        contactLabel1 = new JLabel("01704203089");
        contactLabel1.setFont(new Font("Arial", Font.BOLD, 25));
        contactLabel1.setBounds(330, 100, 300, 30);
        panel.add(contactLabel1);

        contactLabel2 = new JLabel("01832484861");
        contactLabel2.setFont(new Font("Arial", Font.BOLD, 25));
        contactLabel2.setBounds(330, 150, 300, 30);
        panel.add(contactLabel2);

        contactLabel3 = new JLabel("01785647012");
        contactLabel3.setFont(new Font("Arial", Font.BOLD, 25));
        contactLabel3.setBounds(330, 200, 300, 30);
        panel.add(contactLabel3);

        contactLabel4 = new JLabel("01712666175");
        contactLabel4.setFont(new Font("Arial", Font.BOLD, 25));
        contactLabel4.setBounds(330, 250, 300, 30);
        panel.add(contactLabel4);

        contactLabel5 = new JLabel("01535126356");
        contactLabel5.setFont(new Font("Arial", Font.BOLD, 25));
        contactLabel5.setBounds(330, 300, 300, 30);
        panel.add(contactLabel5);

        // Back Button
        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Arial", Font.BOLD, 20));
        backbtn.setBounds(690, 400, 102, 32);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == backbtn)
        {
            form4 f = new form4();
            this.setVisible(false);
            f.setVisible(true);
        }
    }

    public static void main(String[] args)
    {
        form5 f = new form5();
        f.setVisible(true);
    }
}
