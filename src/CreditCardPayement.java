public class CreditCardPayement implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("paymant effectued with credit card for :"+ amount);
    }
}
