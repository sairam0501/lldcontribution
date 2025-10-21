public class CardPayment implements PaymentStrategy{
    public void payment(double amount){
          System.out.println("processing card payment amount: "+amount);
    }
}
