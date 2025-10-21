/*
   Context and Strategy class which are required to created for the payment method
 */
public class Payment {

          public boolean processPaymentDone(double amount,PaymentStrategy paymentStrategy){
              paymentStrategy.payment(amount);
              return true;
          }
}
