package Task3_ATMInterface;

import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String name, double initial) {
        this.accountHolder = name;
        this.balance = initial;
    }

    public double getBalance() { 
        return balance; 
    }

    public void deposit(double amt) {
        if (amt > 0) balance += amt;
    }

    public boolean withdraw(double amt) {
        if (amt > 0 && amt <= balance) {
            balance -= amt;
            return true;
        }
        return false;
    }

    public String getAccountHolder() { 
        return accountHolder; 
    }
}

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acct = new BankAccount("You", 1000.00); // starting balance

        System.out.println("=== Simple ATM ===");
        boolean running = true;
        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1 - Check Balance");
            System.out.println("2 - Deposit");
            System.out.println("3 - Withdraw");
            System.out.println("4 - Exit");
            System.out.print("Option: ");
            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1":
                    System.out.printf("Balance: %.2f\n", acct.getBalance());
                    break;

                case "2":
                    System.out.print("Enter amount to deposit: ");
                    try {
                        double amt = Double.parseDouble(sc.nextLine().trim());
                        if (amt <= 0) {
                            System.out.println("Amount must be positive.");
                        } else {
                            acct.deposit(amt);
                            System.out.printf("Deposited %.2f. New balance: %.2f\n", amt, acct.getBalance());
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case "3":
                    System.out.print("Enter amount to withdraw: ");
                    try {
                        double amt = Double.parseDouble(sc.nextLine().trim());
                        if (amt <= 0) {
                            System.out.println("Amount must be positive.");
                        } else if (acct.withdraw(amt)) {
                            System.out.printf("Withdrew %.2f. New balance: %.2f\n", amt, acct.getBalance());
                        } else {
                            System.out.println("Insufficient funds or invalid amount.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case "4":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Thank you for using the ATM.");
        sc.close();
    }
}