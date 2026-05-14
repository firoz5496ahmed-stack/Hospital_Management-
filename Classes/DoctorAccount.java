package Classes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DoctorAccount extends Account {

    public DoctorAccount() {
    }

    public DoctorAccount(String name, String mobile, String email, String password) {
        super(name, mobile, email, password);
    }

    

    public void addDoctorAccount() throws InvalidDataException {
        if (getName() == null || getMobile() == null || getEmail() == null || getPassword() == null) {
            throw new InvalidDataException("Invalid doctor account data: Name, mobile, email, password");
        }

        try {
            File file = new File(".\\Datas\\doctorData.txt");
            file.createNewFile();

            FileWriter fwrite = new FileWriter(file, true);

            fwrite.write(getEmail() + "\t");
            fwrite.write(getPassword() + "\t");
            fwrite.write(getName() + "\t");
            fwrite.write(getMobile() + "\t");

            fwrite.flush();
            fwrite.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    public boolean checkDoctor(String email, String password) {
        boolean flag = false;
        try {
            File file = new File(".\\Datas\\doctorData.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");
                if (value[0].equals(email) && value[1].equals(password)) {
                    flag = true;
                    break;
                }
            }
            sc.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
        return flag;
    }
}
