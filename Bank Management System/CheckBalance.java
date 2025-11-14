import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class CheckBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_db", "root", "root");

            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            PreparedStatement ps = con.prepareStatement("SELECT name, balance FROM accounts WHERE acc_no=?");
            ps.setInt(1, acc);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Account Holder: " + rs.getString("name"));
                System.out.println("Current Balance: ₹" + rs.getInt("balance"));
            } else {
                System.out.println("Account Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
