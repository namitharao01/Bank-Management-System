import java.sql.*;
import java.util.Scanner;

public class Withdraw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_db", "root", "root");

            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            System.out.print("Enter Amount to Withdraw: ");
            int amount = sc.nextInt();

            PreparedStatement balCheck = con.prepareStatement("SELECT balance FROM accounts WHERE acc_no=?");
            balCheck.setInt(1, acc);
            ResultSet rs = balCheck.executeQuery();

            if (rs.next()) {
                int bal = rs.getInt(1);

                if (bal >= amount) {
                    PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE acc_no=?");
                    ps.setInt(1, amount);
                    ps.setInt(2, acc);
                    ps.executeUpdate();

                    PreparedStatement txn = con.prepareStatement("INSERT INTO transactions(acc_no, txn_type, amount, txn_date) VALUES (?,?,?,CURDATE())");
                    txn.setInt(1, acc);
                    txn.setString(2, "WITHDRAW");
                    txn.setInt(3, amount);
                    txn.executeUpdate();

                    System.out.println("Withdrawal Successful!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

