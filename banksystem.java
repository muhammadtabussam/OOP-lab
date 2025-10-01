
class Customer {
    String name;
    String cnic;
    String address;

    void input(String a, String b, String c) {
        name = a;
        cnic = b;
        address = c;
    }
    void display() {
        System.out.println("name: " + name);
        System.out.println("cnic: " + cnic);
        System.out.println("address: " + address);
    }
}
class Account {
    String account_number;
    String balance;

    void input(String e, String d) {
        account_number = e;
        balance = d;
    }
    void display() {
        System.out.println("account_number: " + account_number);
        System.out.println("balance: " + balance);
    }
}
class SBP {
    double max_withdraw=50000;
    double interest_rate=5;
    public double interestrate() {
        return interest_rate;
    }
    public double maxwithdraw() {
        return max_withdraw;
    }
}
class NBP extends SBP {
    double max_withdraw=10000;
    double interest_rate=7;
    public double interestrate() {
        return interest_rate;
    }
    public double maxwithdraw() {
        return max_withdraw;
    }
}
class HBL extends SBP {
    double max_withdraw = 20000;
    double interest_rate = 8;
    public double interestrate() {
        return interest_rate;
    }
    public double maxwithdraw() {
        return max_withdraw;
    }
}

public class banksystem {
    public static void main(String[] args) {
        Customer c = new Customer();
        c.input("ali", "123456789", "lahore");
        c.display();

        Account a = new Account();
        a.input("123456789", "10000");
        a.display();
     
        SBP s = new SBP();
         System.out.println("SBP   Bank   Details:");
        System.out.println("max_withdraw: " + s.maxwithdraw());
        System.out.println("interest_rate: " + s.interestrate());

        NBP n = new NBP();
        System.out.println("NBP   Bank    Details:");
        System.out.println("max_withdraw: "+ n.maxwithdraw());
        System.out.println("interest_rate: "+ n.interestrate());

        HBL h = new HBL();
        System.out.println("HBL   Bank    Details:");
        System.out.println("max_withdraw: "+ h.maxwithdraw());
        System.out.println("interest_rate: "+ h.interestrate());
    }
}









