public class PaymentContext {
    protected PaymentStrategy paymentStrategy;
    public void affectPayment(double howmuch){
        paymentStrategy.pay(howmuch);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}
