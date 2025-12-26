public class PaypalPayement implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("paymant effectued with paypal for :"+ amount);
    }
}
