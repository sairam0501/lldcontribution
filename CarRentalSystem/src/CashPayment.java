public class CashPayment implements PaymentStrategy {
    public void payment(double amount){
        System.out.println("processing cash payment amount: "+amount);
    }

}
