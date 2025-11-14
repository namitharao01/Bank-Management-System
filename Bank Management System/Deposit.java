import java.sql.*;
import java.util.Scanner;

public class Deposit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_db", "root", "root");

            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            System.out.print("Enter Amount to Deposit: ");
            int amount = sc.nextInt();

            PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE acc_no=?");
            ps.setInt(1, amount);
            ps.setInt(2, acc);
            ps.executeUpdate();

            PreparedStatement txn = con.prepareStatement("INSERT INTO transactions(acc_no, txn_type, amount, txn_date) VALUES (?,?,?,CURDATE())");
            txn.setInt(1, acc);
            txn.setString(2, "DEPOSIT");
            txn.setInt(3, amount);
            txn.executeUpdate();

            System.out.println("Amount Deposited Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

