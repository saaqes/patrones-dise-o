public class Main {
    public static void main(String[] args) {
        PaymentContext pago = new PaymentContext(new PayWithCard());
        pago.pagar(50.0);

        pago.setStrategy(new PayWithPaypal());
        pago.pagar(75.0);
    }
}
