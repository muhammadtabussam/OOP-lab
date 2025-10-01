// Customer.java
class Customer {
    String name;
    String cnic;

    public Customer(String name, String cnic) {
        this.name = name;
        this.cnic = cnic;
    }

    public void showCustomerInfo() {
        System.out.println("Customer Name: " + name);
        System.out.println("CNIC: " + cnic);
    }
}

// Account.java
class Account {
    String accountNumber;
    double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void showAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// SBP.java (Base Class)
class SBP {
    Customer customer;
    Account account;

    public SBP(Customer customer, Account account) {
        this.customer = customer;
        this.account = account;
    }

    public double getInterestRate() {
        return 4.0; // Minimum interest rate as per SBP
    }

    public double getWithdrawalLimit() {
        return 50000.0; // Maximum withdrawal limit per day
    }

    public void showBankPolicy() {
        System.out.println("SBP Minimum Interest Rate: " + getInterestRate() + "%");
        System.out.println("SBP Max Withdrawal Limit: Rs. " + getWithdrawalLimit());
    }
}

// NBP.java
class NBP extends SBP {
    public NBP(Customer customer, Account account) {
        super(customer, account);
    }

    @Override
    public double getInterestRate() {
        return 5.5; // NBP offers higher than minimum
    }
}

// SilkBank.java
class SilkBank extends SBP {
    public SilkBank(Customer customer, Account account) {
        super(customer, account);
    }

    @Override
    public double getInterestRate() {
        return 4.5; // Slightly above SBP minimum
    }
}

// Main class
public class BankSystem {
    public static void main(String[] args) {
        Customer c1 = new Customer("Ali Khan", "42101-1234567-9");
        Account a1 = new Account("SB1001", 200000);

        SBP bank1 = new NBP(c1, a1);
        SBP bank2 = new SilkBank(c1, a1);

        System.out.println("NBP Bank Info:");
        bank1.customer.showCustomerInfo();
        bank1.account.showAccountInfo();
        bank1.showBankPolicy();
        System.out.println("NBP Interest Rate: " + bank1.getInterestRate() + "%\n");

        System.out.println("Silk Bank Info:");
        bank2.customer.showCustomerInfo();
        bank2.account.showAccountInfo();
        bank2.showBankPolicy();
        System.out.println("Silk Bank Interest Rate: " + bank2.getInterestRate() + "%");
    }
}
