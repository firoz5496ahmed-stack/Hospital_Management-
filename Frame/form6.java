package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form6 extends JFrame implements ActionListener 
{
    JPanel panel;
    JLabel titleLabel, heightLabel, weightLabel, resultLabel;
    JButton backbtn, calculatebtn;
    JTextField heightfld, weightfld, resultfld;

    form6() 
    {
        super("Calculate Body Mass Index");
        this.setSize(905, 485);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Calculate Body Mass Index (BMI)");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        titleLabel.setBounds(250, 30, 400, 40);
        panel.add(titleLabel);

        // Height Label
        heightLabel = new JLabel("Height (inches):");
        heightLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        heightLabel.setBounds(200, 120, 150, 30);
        panel.add(heightLabel);

        // Weight Label
        weightLabel = new JLabel("Weight (pounds):");
        weightLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        weightLabel.setBounds(200, 180, 170, 30);
        panel.add(weightLabel);

        // Height Field
        heightfld = new JTextField();
        heightfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        heightfld.setBounds(360, 120, 150, 30);
        panel.add(heightfld);

        // Weight Field
        weightfld = new JTextField();
        weightfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        weightfld.setBounds(360, 180, 150, 30);
        panel.add(weightfld);

        // Result Label
        resultLabel = new JLabel("BMI:");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        resultLabel.setBounds(200, 240, 50, 30);
        panel.add(resultLabel);

        // Result Field
        resultfld = new JTextField();
        resultfld.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        resultfld.setBounds(250, 240, 150, 30);
        resultfld.setEditable(false);
        panel.add(resultfld);

        // Calculate Button
        calculatebtn = new JButton("Calculate");
        calculatebtn.setFont(new Font("Arial", Font.BOLD, 20));
        calculatebtn.setBounds(420, 240, 150, 30);
        calculatebtn.addActionListener(this);
        panel.add(calculatebtn);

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
        if (ae.getSource() == calculatebtn) 
        {
            String H = heightfld.getText();
            String W = weightfld.getText();

            if (H.isEmpty() || W.isEmpty()) 
            {
                JOptionPane.showMessageDialog(this, "Enter Details First");
            } 
            else 
            {
                try 
                {
                    float Height = Float.parseFloat(H);
                    float Weight = Float.parseFloat(W);
                    float H1 = Height * 0.0254F;
                    float H2 = H1 * H1;
                    float result = Weight / H2;

                    if (result < 18.5) 
                    {
                        resultfld.setForeground(Color.ORANGE);
                    } 
                    else if (result < 25) 
                    {
                        resultfld.setForeground(Color.GREEN);
                    } 
                    else if (result < 35) 
                    {
                        resultfld.setForeground(Color.ORANGE);
                    } 
                    else 
                    {
                        resultfld.setForeground(Color.RED);
                    }

                    resultfld.setText(String.format("%.2f", result));
                } 
                catch (NumberFormatException e) 
                {
                    JOptionPane.showMessageDialog(this, "Please enter valid numbers");
                }
            }
        } 
        else if (ae.getSource() == backbtn) 
        {
            form4 f1 = new form4();
            f1.setVisible(true);
            this.setVisible(false);
        }
    }

    public static void main(String[] args) 
    {
        form6 f = new form6();
        f.setVisible(true);
    }
}
