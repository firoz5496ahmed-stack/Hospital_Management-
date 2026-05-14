package Frame;

import javax.swing.*;
import java.awt.*;

public class doctor1 extends JFrame {
    JPanel panel;
    JLabel titleLabel, nameLabel, specializationLabel, qualificationLabel, experienceLabel, contactLabel;

    doctor1() {
        super("Doctor-1 Details");
        this.setSize(650, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Doctor-1 Details");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setBounds(230, 20, 200, 30);
        panel.add(titleLabel);

        // Doctor Information Labels
        nameLabel = new JLabel("Name: Dr. Mahmudul Hasan");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        nameLabel.setBounds(50, 80, 300, 25);
        panel.add(nameLabel);

        specializationLabel = new JLabel("Specialization: Cardiologist");
        specializationLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        specializationLabel.setBounds(50, 120, 300, 25);
        panel.add(specializationLabel);

        qualificationLabel = new JLabel("Qualification: MBBS, MD (Cardiology)");
        qualificationLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        qualificationLabel.setBounds(50, 160, 400, 25);
        panel.add(qualificationLabel);

        experienceLabel = new JLabel("Experience: 15 years in Cardiology");
        experienceLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        experienceLabel.setBounds(50, 200, 400, 25);
        panel.add(experienceLabel);

        contactLabel = new JLabel("Contact: +880123456789");
        contactLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        contactLabel.setBounds(50, 240, 300, 25);
        panel.add(contactLabel);

        this.add(panel);
    }

    public static void main(String[] args) {
        doctor1 d = new doctor1();
        d.setVisible(true);
    }
}
