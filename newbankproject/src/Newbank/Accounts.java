package Newbank;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Accounts {

    Scanner sc = new Scanner(System.in);

    // Create new account
    public void createAccount() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            System.out.print("Enter initial deposit: ");
            double balance = sc.nextDouble();
            sc.nextLine(); // clear buffer

            String query = "INSERT INTO accounts (name, password, balance) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, password);
            pst.setDouble(3, balance);

            int rows = pst.executeUpdate();
            System.out.println("Account created successfully! " + rows + " row(s) affected.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deposit money
    public void deposit() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter account number: ");
            int accNo = sc.nextInt();
            System.out.print("Enter deposit amount: ");
            double amount = sc.nextDouble();

            String query = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setDouble(1, amount);
            pst.setInt(2, accNo);

            int rows = pst.executeUpdate();
            if (rows > 0) {
				System.out.println("Deposit successful!");
			} else {
				System.out.println("Account not found!");
			}
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Withdraw money
    public void withdraw() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter account number: ");
            int accNo = sc.nextInt();
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            // Check balance first
            String checkQuery = "SELECT balance FROM accounts WHERE account_no = ?";
            PreparedStatement checkPst = con.prepareStatement(checkQuery);
            checkPst.setInt(1, accNo);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                if (currentBalance >= amount) {
                    String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE account_no = ?";
                    PreparedStatement pst = con.prepareStatement(updateQuery);
                    pst.setDouble(1, amount);
                    pst.setInt(2, accNo);
                    pst.executeUpdate();
                    System.out.println("Withdrawal successful!");
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Account not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Check balance
    public void checkBalance() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter account number: ");
            int accNo = sc.nextInt();
            System.out.print("Enter password: ");
            sc.nextLine(); // clear buffer
            String pass = sc.nextLine();

            String query = "SELECT name, balance FROM accounts WHERE account_no = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, accNo);
            pst.setString(2, pass);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Invalid account number or password!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete account
    public void deleteAccount() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter account number: ");
            int accNo = sc.nextInt();
            System.out.print("Enter password to confirm: ");
            sc.nextLine(); // clear buffer
            String pass = sc.nextLine();

            // Verify account exists first
            String checkQuery = "SELECT * FROM accounts WHERE account_no = ? AND password = ?";
            PreparedStatement checkPst = con.prepareStatement(checkQuery);
            checkPst.setInt(1, accNo);
            checkPst.setString(2, pass);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                String deleteQuery = "DELETE FROM accounts WHERE account_no = ?";
                PreparedStatement pst = con.prepareStatement(deleteQuery);
                pst.setInt(1, accNo);
                pst.executeUpdate();
                System.out.println("Account deleted successfully!");
            } else {
                System.out.println("Invalid account number or password!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
