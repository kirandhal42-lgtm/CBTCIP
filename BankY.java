import java.io.*;
import java.util.*;

class Account implements Serializable {
    int accNo;
    String name;
    double balance;

    public Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Successfully!");
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

 class BankMgmtSystem {
    static final String FILE_NAME = "bank.dat";
    static Scanner sc = new Scanner(System.in);

    
    static List<Account> loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Account>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    
    static void saveAccounts(List<Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    
    static Account findAccount(List<Account> accounts, int accNo) {
        for (Account acc : accounts) {
            if (acc.accNo == accNo) {
                return acc;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        List<Account> accounts = loadAccounts();
        int choice;

        do {
            System.out.println("BankMgmtSystem Menu ");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Account");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    accounts.add(new Account(accNo, name, balance));
                    saveAccounts(accounts);
                    System.out.println("Account Created!");
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    Account acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        System.out.print("Enter Amount: ");
                        acc.deposit(sc.nextDouble());
                        saveAccounts(accounts);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        System.out.print("Enter Amount: ");
                        acc.withdraw(sc.nextDouble());
                        saveAccounts(accounts);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter From Account No: ");
                    int from = sc.nextInt();
                    System.out.print("Enter To Account No: ");
                    int to = sc.nextInt();

                    Account accFrom = findAccount(accounts, from);
                    Account accTo = findAccount(accounts, to);

                    if (accFrom != null && accTo != null) {
                        System.out.print("Enter Amount: ");
                        double amt = sc.nextDouble();

                        if (accFrom.balance >= amt) {
                            accFrom.withdraw(amt);
                            accTo.deposit(amt);
                            saveAccounts(accounts);
                            System.out.println("Transfer Successful!");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        acc.display();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using BankY!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 6);
    }
}