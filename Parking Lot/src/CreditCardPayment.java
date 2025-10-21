public class CreditCardPayment implements PaymentStrategy{

    public void paymentAmount(double amount){
           System.out.println("Processing using Credit Card:$"+amount);
    }
}
