public class UpiMethodPayment implements PaymentStrategy{

    public void paymentAmount(double amount){
        System.out.println("Processing using UPI mode:$"+amount);
    }
}
