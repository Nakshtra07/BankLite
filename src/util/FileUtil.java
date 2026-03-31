package util;

import java.io.*;
import java.util.*;
import model.*;

public class FileUtil {

    public static void saveAccounts(List<Account> accounts) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdir();

            PrintWriter pw = new PrintWriter(new FileWriter("data/accounts.txt"));

            for (Account acc : accounts) {
                String type = (acc instanceof CurrentAccount) ? "CURRENT" : "SAVINGS";

                pw.println(acc.getAccountNumber() + "," +
                           acc.getName() + "," +
                           acc.getPin() + "," +
                           acc.getBalance() + "," +
                           type);
            }

            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    public static List<Account> loadAccounts() {
        List<Account> list = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("data/accounts.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int accNo = Integer.parseInt(data[0]);
                String name = data[1];
                int pin = Integer.parseInt(data[2]);
                double bal = Double.parseDouble(data[3]);
                String type = data[4];

                if (type.equals("CURRENT"))
                    list.add(new CurrentAccount(accNo, name, pin, bal));
                else
                    list.add(new SavingsAccount(accNo, name, pin, bal));
            }

            br.close();
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }

        return list;
    }
}