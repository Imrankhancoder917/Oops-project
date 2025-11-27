import java.util.*;

class Customer {
    int id;
    String name;

    Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Account {
    int accountId;
    Customer customer;
    double balance = 0;
    List<String> transactions = new ArrayList<>();

    Account(int accountId, Customer customer) {
        this.accountId = accountId;
        this.customer = customer;
    }

    void deposit(double amt) {
        balance += amt;
        transactions.add("Deposited: " + amt);
    }

    void withdraw(double amt) {
        balance -= amt;
        transactions.add("Withdrawn: " + amt);
    }

    public String toString() {
        return accountId + " | " + customer.name + " | Balance: " + balance;
    }
}

public class bank {

    static Map<Integer, Account> accounts = new HashMap<>();
    static int accSeq = 1, custSeq = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n==== BANK MENU ====");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Statement");
            System.out.println("6. List All Accounts");
            System.out.println("7. Search Accounts");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> openAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> transfer();
                case 5 -> statement();
                case 6 -> listAll();
                case 7 -> search();
                case 0 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void openAccount() {
        System.out.print("Enter customer name: ");
        sc.nextLine();
        String name = sc.nextLine();

        Customer c = new Customer(custSeq++, name);
        Account a = new Account(accSeq++, c);

        accounts.put(a.accountId, a);

        System.out.println("Account Created! ID = " + a.accountId);
    }

    static void deposit() {
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        Account a = accounts.get(id);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        a.deposit(amt);
        System.out.println("Deposited successfully!");
    }

    static void withdraw() {
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        Account a = accounts.get(id);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        if (a.balance < amt) {
            System.out.println("Insufficient balance!");
            return;
        }

        a.withdraw(amt);
        System.out.println("Withdrawn successfully!");
    }

    static void transfer() {
        System.out.print("From Account ID: ");
        int from = sc.nextInt();
        Account a1 = accounts.get(from);

        System.out.print("To Account ID: ");
        int to = sc.nextInt();
        Account a2 = accounts.get(to);

        if (a1 == null || a2 == null) {
            System.out.println("Invalid account(s)!");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        if (a1.balance < amt) {
            System.out.println("Insufficient balance!");
            return;
        }

        a1.withdraw(amt);
        a2.deposit(amt);

        System.out.println("Transfer successful!");
    }

    static void statement() {
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        Account a = accounts.get(id);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("\n== STATEMENT for Acc " + id + " ==");
        for (String t : a.transactions) {
            System.out.println(t);
        }
        System.out.println("Current Balance: " + a.balance);
    }

    static void listAll() {
        System.out.println("\n== ALL ACCOUNTS ==");
        for (Account a : accounts.values()) {
            System.out.println(a);
        }
    }

    static void search() {
        System.out.print("Enter name to search: ");
        sc.nextLine();
        String key = sc.nextLine().toLowerCase();

        System.out.println("\n== Search Result ==");
        for (Account a : accounts.values()) {
            if (a.customer.name.toLowerCase().contains(key)) {
                System.out.println(a);
            }
        }
    }
}