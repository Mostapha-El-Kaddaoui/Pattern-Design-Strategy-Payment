public class Test {
    static void main(String[] args) {
        PaymentContext paymentContext = new PaymentContext();
        paymentContext.setPaymentStrategy(new CreditCardPayement());
        paymentContext.affectPayment(200);
        paymentContext.setPaymentStrategy(new PaypalPayement());
        paymentContext.affectPayment(450.5);
        paymentContext.setPaymentStrategy(new CryptoPayement());
        paymentContext.affectPayment(999.99);
    }
}
