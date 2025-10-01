
    abstract class PaymentMethod {
    public abstract void processPayment(double amount);
        public abstract void generateReceipt(double amount);
    public void startTransaction() {
        System.out.println("Transaction started.\n");
    }
}
class CreditCardPayment extends PaymentMethod {
     double amount;
    public void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing credit card payment of Rs. " + amount + "\n");
    }
    public void generateReceipt(double amount) {
        System.out.println("Receipt: Paid using Credit Card.\n");
    }
}
class PayPalPayment extends PaymentMethod {
    private double amount;
    public void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing PayPal payment of Rs. " + amount + "\n");
    }
    public void generateReceipt(double amount) {
        System.out.println("Receipt: Paid using PayPal.\n");
    }
}
class JazzCashPayment extends PaymentMethod {
    private double amount;
    public void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing JazzCash payment of Rs. " + amount + "\n");
    }
    public void generateReceipt(double amount) {
        System.out.println("Receipt: Paid using JazzCash in java\n");
    }
}
class payment{
    public static void main(String[] args) {
        PaymentMethod payment1 = new CreditCardPayment();
        payment1.startTransaction();
        payment1.processPayment(2000.0);
        payment1.generateReceipt(2000.0);
        PaymentMethod payment2 = new PayPalPayment();
        payment2.startTransaction();
        payment2.processPayment(3500.0);
        payment2.generateReceipt(3500.0);
        PaymentMethod payment3 = new JazzCashPayment();
        payment3.startTransaction();
        payment3.processPayment(1000.0);
        payment3.generateReceipt(1000.0);
    }
 }
// Abstraction means showing only important things and hiding extra details.
// In this code, the PaymentMethod class gives a basic idea of how payment works but does not explain how.
// The other classes like CreditCardPayment, PayPalPayment, and JazzCashPayment explain the details in their own way.
// The main program use these classes without knowing how they work inside — it just calls the same methods.
