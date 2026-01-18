package Bank;

import java.sql.*;

public class BankDAO {

    // CREATE ACCOUNT
    public void createAccount(Account acc) {
        Connection con = DBConnection.getConnection();
        if (con == null) return;
      
        String sql = "INSERT INTO account (acc_no, name, balance) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, acc.getAccNo());
            ps.setString(2, acc.getName());
            ps.setDouble(3, acc.getBalance());

            ps.executeUpdate();
            System.out.println("Account created successfully!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DEPOSIT
    public void deposit(int accNo, double amount) {
    	 
        String sql = "UPDATE account SET balance = balance + ? WHERE acc_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accNo);
            ps.executeUpdate();

            System.out.println("Amount deposited!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WITHDRAW
    public void withdraw(int accNo, double amount) {
        String checkSql = "SELECT balance FROM account WHERE acc_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            checkPs.setInt(1, accNo);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");

                if (balance >= amount) {
                    String updateSql = "UPDATE account SET balance = balance - ? WHERE acc_no = ?";
                    PreparedStatement ps = con.prepareStatement(updateSql);
                    ps.setDouble(1, amount);
                    ps.setInt(2, accNo);
                    ps.executeUpdate();

                    System.out.println(" Withdrawal successful");
                } else {
                    System.out.println("Insufficient balance");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CHECK BALANCE
    public void checkBalance(int accNo) {
        String sql = "SELECT balance FROM account WHERE acc_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Current Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println(" Account not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
