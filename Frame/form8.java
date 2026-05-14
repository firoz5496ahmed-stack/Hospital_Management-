// BOOK APPOINTMENT

package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form8 extends JFrame implements ActionListener {
    JPanel panel;
    JLabel titleLabel;
    JButton backbtn, b1, b2, b3, b4, b5, b6;
    JLabel doctor1Label, doctor2Label, doctor3Label, doctor4Label, doctor5Label, doctor6Label;

    form8() {
        super("Book Appointment");
        this.setSize(1010, 560);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(0xDDEEFF));

        titleLabel = new JLabel("Book Appointment");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setBounds(300, 20, 400, 50);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);

        // Adding doctor information directly
        doctor1Label = new JLabel("Dr. Mahmudul Hasan - Cardiologist");
        doctor1Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor1Label.setBounds(100, 100, 400, 30);
        panel.add(doctor1Label);

        b1 = new JButton("Book Appointment");
        b1.setFont(new Font("Arial", Font.PLAIN, 16));
        b1.setBounds(550, 100, 200, 30);
        b1.addActionListener(this);
        panel.add(b1);

        doctor2Label = new JLabel("Dr. Nusrat Jahan - Neurologist");
        doctor2Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor2Label.setBounds(100, 150, 400, 30);
        panel.add(doctor2Label);

        b2 = new JButton("Book Appointment");
        b2.setFont(new Font("Arial", Font.PLAIN, 16));
        b2.setBounds(550, 150, 200, 30);
        b2.addActionListener(this);
        panel.add(b2);

        doctor3Label = new JLabel("Dr. Anisul Haque - Dermatologist");
        doctor3Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor3Label.setBounds(100, 200, 400, 30);
        panel.add(doctor3Label);

        b3 = new JButton("Book Appointment");
        b3.setFont(new Font("Arial", Font.PLAIN, 16));
        b3.setBounds(550, 200, 200, 30);
        b3.addActionListener(this);
        panel.add(b3);

        doctor4Label = new JLabel("Dr. Shakila Akhter - Pediatrician");
        doctor4Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor4Label.setBounds(100, 250, 400, 30);
        panel.add(doctor4Label);

        b4 = new JButton("Book Appointment");
        b4.setFont(new Font("Arial", Font.PLAIN, 16));
        b4.setBounds(550, 250, 200, 30);
        b4.addActionListener(this);
        panel.add(b4);

        doctor5Label = new JLabel("Dr. Tahmina Rahman - Gynecologist");
        doctor5Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor5Label.setBounds(100, 300, 400, 30);
        panel.add(doctor5Label);

        b5 = new JButton("Book Appointment");
        b5.setFont(new Font("Arial", Font.PLAIN, 16));
        b5.setBounds(550, 300, 200, 30);
        b5.addActionListener(this);
        panel.add(b5);

        doctor6Label = new JLabel("Dr. Imran Hossain - Orthopedic Surgeon");
        doctor6Label.setFont(new Font("Arial", Font.PLAIN, 18));
        doctor6Label.setBounds(100, 350, 400, 30);
        panel.add(doctor6Label);

        b6 = new JButton("Book Appointment");
        b6.setFont(new Font("Arial", Font.PLAIN, 16));
        b6.setBounds(550, 350, 200, 30);
        b6.addActionListener(this);
        panel.add(b6);

        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Arial", Font.BOLD, 16));
        backbtn.setBounds(450, 450, 100, 30);
        backbtn.addActionListener(this);
        backbtn.setBackground(new Color(0x2E8B57));
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backbtn) {
            form4 f = new form4();
            this.setVisible(false);
            f.setVisible(true);
        } else if (ae.getSource() == b1) {
            doctorappointment1 d = new doctorappointment1();
            d.setVisible(true);
        } else if (ae.getSource() == b2) {
            doctorappointment2 d = new doctorappointment2();
            d.setVisible(true);
        } else if (ae.getSource() == b3) {
            doctorappointment3 d = new doctorappointment3();
            d.setVisible(true);
        } else if (ae.getSource() == b4) {
            doctorappointment4 d = new doctorappointment4();
            d.setVisible(true);
        } else if (ae.getSource() == b5) {
            doctorappointment5 d = new doctorappointment5();
            d.setVisible(true);
        } else if (ae.getSource() == b6) {
            doctorappointment6 d = new doctorappointment6();
            d.setVisible(true);
        }
    }

    public static void main(String args[]) {
        form8 f = new form8();
        f.setVisible(true);
    }
}
