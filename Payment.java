package Test2;

abstract class Payment {
    abstract void pay(double amount);
}
class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Payment Mode: Credit Card");
        System.out.println("Amount Paid: ₹" + amount);
    }
}
class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Payment Mode: UPI");
        System.out.println("Amount Paid: ₹" + amount);
    }
}
class Main {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();

        p1.pay(1500);
        p2.pay(750);
    }
}

