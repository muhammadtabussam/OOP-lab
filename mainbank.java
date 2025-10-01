abstract class Bank {
    abstract int getBalance();
}
class BankA extends Bank {
     int balance = 100;
    int getBalance() {
        return balance;
    }
}
class BankB extends Bank {
 int balance = 150;
   int getBalance() {
        return balance;
    }
}
class BankC extends Bank {
     int balance = 200;
    int getBalance() {
        return balance;
    }
}
public class mainbank {
    public static void main(String[] args) {
        Bank a = new BankA();
        Bank b = new BankB();
        Bank c = new BankC();
        System.out.println("Bank A balance: $" + a.getBalance());
        System.out.println("Bank B balance: $" + b.getBalance());
        System.out.println("Bank C balance: $" + c.getBalance());
    }
}