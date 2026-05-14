package Frame;

import javax.swing.*;
import java.awt.*;

public class doctor5 extends JFrame {
    JPanel panel;
    JLabel titleLabel, nameLabel, specializationLabel, qualificationLabel, experienceLabel, contactLabel;

    doctor5() {
        super("Doctor-5 Details");
        this.setSize(650, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY); // Set background color

        // Title Label
        titleLabel = new JLabel("Doctor-5 Details");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setBounds(230, 20, 200, 30);
        panel.add(titleLabel);

        // Doctor Information Labels
        nameLabel = new JLabel("Name: Dr. Tahmina Rahman");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        nameLabel.setBounds(50, 80, 300, 25);
        panel.add(nameLabel);

        specializationLabel = new JLabel("Specialization: Gynecologist");
        specializationLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        specializationLabel.setBounds(50, 120, 300, 25);
        panel.add(specializationLabel);

        qualificationLabel = new JLabel("Qualification: MBBS, MS (Obstetrics and Gynecology)");
        qualificationLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        qualificationLabel.setBounds(50, 160, 400, 25);
        panel.add(qualificationLabel);

        experienceLabel = new JLabel("Experience: 12 years in Gynecology");
        experienceLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        experienceLabel.setBounds(50, 200, 400, 25);
        panel.add(experienceLabel);

        contactLabel = new JLabel("Contact: +880789789789");
        contactLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        contactLabel.setBounds(50, 240, 300, 25);
        panel.add(contactLabel);

        this.add(panel);
    }

    public static void main(String[] args) {
        doctor5 d = new doctor5();
        d.setVisible(true);
    }
}
