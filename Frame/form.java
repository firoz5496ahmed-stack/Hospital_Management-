package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel welcomeLabel;
    JButton startButton;

    public form()
    {
        super("Hospital Management System");
        this.setSize(1000, 580);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        // Welcome Label
        welcomeLabel = new JLabel("Welcome to Hospital Management System", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 32));
        welcomeLabel.setBounds(100, 50, 800, 100);
        panel.add(welcomeLabel);

        // Start Button
        startButton = new JButton("Start");
        startButton.setFont(new Font("Serif", Font.BOLD, 24));
        startButton.setBounds(400, 300, 200, 50);
        startButton.addActionListener(this);
        panel.add(startButton);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == startButton)
        {
            form1 f = new form1();
            this.setVisible(false);
            f.setVisible(true);
        }
    }

    public static void main(String[] args)
    {
        form f = new form();
        f.setVisible(true);
    }
}
