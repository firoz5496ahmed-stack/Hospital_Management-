// DOCTOR APPOINTMENT 1

package Frame;

import javax.swing.*;
import Classes.Account;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class doctorappointment1 extends JFrame implements ActionListener {
    JPanel panel;
    JLabel titleLabel, doctorInfoLabel, genderLabel, ageLabel, scheduleLabel;
    JButton confirmbtn, backbtn;
    JRadioButton malebtn, femalebtn;
    JTextField agefld;
    ButtonGroup genderGroup;
    JComboBox<String> schedulebox;

    String[][] doctors = {
    	    {"Dr. Mahmudul Hasan", "Cardiologist"},
    	    {"Dr. Nusrat Jahan", "Neurologist"},
    	    {"Dr. Anisul Haque", "Dermatologist"},
    	    {"Dr. Shakila Akhter", "Pediatrician"},
    	    {"Dr. Tahmina Rahman", "Gynecologist"},
    	    {"Dr. Imran Hossain", "Orthopedic Surgeon"}
    	};

    doctorappointment1() {
        super("Doctor Appointment Confirmation");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(0xF0F8FF));

        titleLabel = new JLabel("Confirm Your Appointment");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(150, 20, 300, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);

        doctorInfoLabel = new JLabel(doctors[0][0] + " (" + doctors[0][1] + ")");
        doctorInfoLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        doctorInfoLabel.setBounds(150, 60, 300, 30);
        doctorInfoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(doctorInfoLabel);

        genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        genderLabel.setBounds(150, 100, 100, 30);
        panel.add(genderLabel);

        malebtn = new JRadioButton("Male");
        malebtn.setFont(new Font("Arial", Font.PLAIN, 16));
        malebtn.setBounds(250, 100, 70, 30);
        malebtn.setBackground(new Color(0xF0F8FF));
        panel.add(malebtn);

        femalebtn = new JRadioButton("Female");
        femalebtn.setFont(new Font("Arial", Font.PLAIN, 16));
        femalebtn.setBounds(330, 100, 90, 30);
        femalebtn.setBackground(new Color(0xF0F8FF));
        panel.add(femalebtn);

        genderGroup = new ButtonGroup();
        genderGroup.add(malebtn);
        genderGroup.add(femalebtn);

        ageLabel = new JLabel("Age:");
        ageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        ageLabel.setBounds(150, 140, 100, 30);
        panel.add(ageLabel);

        agefld = new JTextField();
        agefld.setFont(new Font("Arial", Font.PLAIN, 16));
        agefld.setBounds(250, 140, 100, 30);
        panel.add(agefld);

        scheduleLabel = new JLabel("Schedule:");
        scheduleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        scheduleLabel.setBounds(150, 180, 100, 30);
        panel.add(scheduleLabel);

        String[] items = { "7:00 PM - 7:45 PM", "8:00 PM - 8:45 PM", "9:00 PM - 9:45 PM" };
        schedulebox = new JComboBox<>(items);
        schedulebox.setFont(new Font("Arial", Font.PLAIN, 16));
        schedulebox.setBounds(250, 180, 200, 30);
        panel.add(schedulebox);

        confirmbtn = new JButton("Confirm Appointment");
        confirmbtn.setFont(new Font("Arial", Font.BOLD, 16));
        confirmbtn.setBounds(200, 250, 200, 40);
        confirmbtn.addActionListener(this);
        confirmbtn.setBackground(new Color(0x4CAF50));
        confirmbtn.setForeground(Color.WHITE);
        panel.add(confirmbtn);

        backbtn = new JButton("Back");
        backbtn.setFont(new Font("Arial", Font.BOLD, 16));
        backbtn.setBounds(10, 320, 100, 30);
        backbtn.addActionListener(this);
        backbtn.setBackground(new Color(0x2E8B57));
        backbtn.setForeground(Color.WHITE);
        panel.add(backbtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == confirmbtn) {
            JOptionPane.showMessageDialog(this, "Your Appointment has been confirmed");

            appendAppointmentToFile();
            form4 f = new form4();
            this.setVisible(false);
            f.setVisible(true);
        } else if (ae.getSource() == backbtn) {
            this.setVisible(false);
            form8 f = new form8();
            f.setVisible(true);
        }
    }

    Account acc = new Account();

    private String userEmail = acc.getUserEmail();

    private void appendAppointmentToFile() {
        // 6\tuserEmail\tage\tgender\tschedule
        String age = agefld.getText();
        String gender = malebtn.isSelected() ? "male" : "female";
        String schedule = (String) schedulebox.getSelectedItem();
        try {
            File file = new File(".\\Datas\\appointmentData.txt");
            FileWriter fwrite = new FileWriter(file, true);
            file.createNewFile();
            fwrite.write("one\t" + userEmail + "\t" + age + "\t" + gender + "\t" + schedule + "\n");
            fwrite.flush();
            fwrite.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String args[]) {
        doctorappointment1 a = new doctorappointment1();
        a.setVisible(true);
    }
}
