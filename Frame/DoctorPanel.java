package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import Classes.Account;
import java.util.*;
import java.io.*;

public class DoctorPanel extends JFrame implements ActionListener, MouseListener {
    JPanel panel;
    JLabel label;
    JButton deletebtn, backbtn;
    JTable table;
    JScrollPane scroll;
    DefaultTableModel model;

    private String[] columns = {"Doctor","Email", "Age", "Gender", "Time"};
    private String[] rows = new String[4]; 

    private void loadInformation() {
        Account acc = new Account();
        String docId = acc.getUserEmail();
        try {
            File file = new File(".\\Datas\\appointmentData.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
//                System.out.println(line);
                String[] value = line.split("\t");
                
                if (value[0].equals(docId)) {
                    model.addRow(new Object[] {value[0], value[1], value[2], value[3], value[4]});
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("File not found");
        }
    }

    DoctorPanel() {
        super("Doctor Management");
        this.setSize(1010, 555);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        this.add(panel);

        label = new JLabel("Doctor Management");
        label.setFont(new Font("Arial", Font.BOLD, 30));
        label.setBounds(350, 10, 300, 50);
        panel.add(label);

        // Show the table only
        model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);
        table = new JTable();
        table.setModel(model);
        table.setSelectionBackground(Color.yellow);
        table.setBackground(Color.white);
        table.setRowHeight(30);
        table.setAutoCreateRowSorter(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.addMouseListener(this);

        scroll = new JScrollPane(table);
        scroll.setBounds(50, 70, 900, 300);
        panel.add(scroll);

        loadInformation();

        deletebtn = new JButton("Delete");
        deletebtn.setBounds(200, 400, 100, 30);
        deletebtn.addActionListener(this);
        panel.add(deletebtn);

        backbtn = new JButton("Back");
        backbtn.setBounds(50, 400, 100, 30);
        backbtn.addActionListener(this);
        panel.add(backbtn);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deletebtn) {
            int numberOfRow = table.getSelectedRow();
            if (numberOfRow >= 0) {
                model.removeRow(numberOfRow);
                writeToFile();
            } else {
                JOptionPane.showMessageDialog(this, "No row has been selected for deletion!");
            }
        } else if (ae.getSource() == backbtn) {
            DoctorLogin f = new DoctorLogin();
            f.setVisible(true);
            this.setVisible(false);
        }
    }

    private void writeToFile() {
        try (FileWriter fwrite = new FileWriter(".\\Datas\\appointmentData.txt")) {
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    fwrite.write(model.getValueAt(i, j).toString());
                    if (j != model.getColumnCount() - 1) {
                        fwrite.write("\t");
                    }
                }
                fwrite.write("\n");
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    @Override
    public void mouseClicked(MouseEvent me) {
        // Not needed for this functionality
    }

    @Override
    public void mousePressed(MouseEvent me) {}

    @Override
    public void mouseReleased(MouseEvent me) {}

    @Override
    public void mouseEntered(MouseEvent me) {}

    @Override
    public void mouseExited(MouseEvent me) {}

    public static void main(String[] args) {
        new DoctorPanel();
    }
}
