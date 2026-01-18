package Bank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankDAO dao = new BankDAO();

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    Account acc = new Account(accNo, name, bal);
                    dao.createAccount(acc);
                    break;

                case 2:
                    System.out.print("Account No: ");
                    int acc1=sc.nextInt();
                    System.out.println("Enter the amount to be deposite:");
                    double dep=sc.nextDouble();
                    dao.deposit(acc1, dep);
                    break;

                case 3:
                    System.out.print("Account No: ");
                    int accdep=sc.nextInt();
                    System.out.println("Enter the amount to be withdraw:");
                    double accdepo=sc.nextDouble();
                    dao.withdraw(accdep, accdepo);
                    break;

                case 4:
                    System.out.print("Account No: ");
             
                    dao.checkBalance(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;
            }
        }
    }
}
