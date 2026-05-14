// Login as ADMIN, USER, DOCTOR, or DONOR

package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form1 extends JFrame implements ActionListener {
    JPanel panel;
    JLabel titleLabel;
    JButton adminbtn, userbtn, doctorbtn, donorbtn;

    public form1() {
        super("Login as ADMIN, USER, DOCTOR, or DONOR");
        this.setSize(400, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(0xDDEEFF));

        titleLabel = new JLabel("Login as ADMIN, USER, DOCTOR, or DONOR");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(25, 20, 350, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);

        adminbtn = new JButton("Admin");
        adminbtn.setFont(new Font("Arial", Font.BOLD, 16));
        adminbtn.setBounds(50, 80, 120, 50);
        adminbtn.setBackground(new Color(0x2E8B57));
        adminbtn.setForeground(Color.WHITE);
        adminbtn.addActionListener(this);
        panel.add(adminbtn);

        userbtn = new JButton("User");
        userbtn.setFont(new Font("Arial", Font.BOLD, 16));
        userbtn.setBounds(200, 80, 120, 50);
        userbtn.setBackground(new Color(0x4682B4));
        userbtn.setForeground(Color.WHITE);
        userbtn.addActionListener(this);
        panel.add(userbtn);

        doctorbtn = new JButton("Doctor");
        doctorbtn.setFont(new Font("Arial", Font.BOLD, 16));
        doctorbtn.setBounds(50, 160, 120, 50);
        doctorbtn.setBackground(new Color(0x8B0000));
        doctorbtn.setForeground(Color.WHITE);
        doctorbtn.addActionListener(this);
        panel.add(doctorbtn);

        this.add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == userbtn) {
            form2 f = new form2();
            this.setVisible(false);
            f.setVisible(true);
        } else if (ae.getSource() == adminbtn) {
            AdminLogin a = new AdminLogin();
            a.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == doctorbtn) {
            DoctorLogin d = new DoctorLogin();
            d.setVisible(true);
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        form1 f = new form1();
        f.setVisible(true);
    }
}
