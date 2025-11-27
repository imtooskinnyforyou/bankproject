package Newbank;


import java.util.Scanner;

public class BankManagementMain {

    public static void main(String[] args) {
        Accounts acc = new Accounts();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=====  BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    acc.createAccount();
                    break;
                case 2:
                    acc.deposit();
                    break;
                case 3:
                    acc.withdraw();
                    break;
                case 4:
                    acc.checkBalance();
                    break;
                case 5:
                    acc.deleteAccount();
                    break;
                case 6:
                    System.out.println("Thank you for using Bank Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
