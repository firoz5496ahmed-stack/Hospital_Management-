package Classes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Account {

    private String name;
    private String mobile;
    private String email;
    private String password;

    public Account() {
    }

    public Account(String name, String mobile, String email, String password) {
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getMobile() {
        return mobile;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void addAccount() throws InvalidDataException {
        if (name == null || mobile == null || email == null || password == null) {
            throw new InvalidDataException("Invalid account data: Name, mobile, email, or password is null");
        }

        try {
            File file = new File(".\\Datas\\userData.txt");
            file.createNewFile();

            FileWriter fwrite = new FileWriter(file, true);

            fwrite.write(getName() + "\t");
            fwrite.write(getMobile() + "\t");
            fwrite.write(getEmail() + "\t");
            fwrite.write(getPassword() + "\n");

            fwrite.flush();
            fwrite.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    public boolean checkAccount(String email, String password) {
        boolean flag = false;
        try {
            File file = new File(".\\Datas\\userData.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");
                if (value[2].equals(email) && value[3].equals(password)) {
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

    public String getUserEmail() {
        Scanner sc;
        String email = "";
        try {
            sc = new Scanner(new File(".\\Datas\\loggedInUser.txt"));
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");
                email = value[0];
            }
            sc.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
        return email;
    }
}
