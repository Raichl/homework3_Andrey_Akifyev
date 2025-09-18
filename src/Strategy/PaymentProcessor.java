package Strategy;
//класс отвечающий за выбор системы оплаты
public class PaymentProcessor {
    private InterfacePayment paymentStrategy;

    private void setPaymentStrategy(InterfacePayment paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    //выбор стратегии оплаты в зависимости от типа оплаты
    public void payment(InterfacePayment payStrategy,double amount){
        setPaymentStrategy(payStrategy);
        if (paymentStrategy == null){
            throw new IllegalStateException("set payment strategy first");
        }else {
            paymentStrategy.paymentProcess(amount);
        }
    }
//примеры использования
    public static void main(String[] args) {
        PaymentProcessor process = new PaymentProcessor();
        double exampleAmount = 100.0;

        InterfacePayment cardPay = new CardPayment("5555555...","111");
        process.payment(cardPay,exampleAmount);

        InterfacePayment spbPay = new SBPPayment("312312413");
        process.payment(spbPay,exampleAmount);

        InterfacePayment cryptoPay = new CryptoPayment("XXXX-XXX-XXX");
        process.payment(cryptoPay,exampleAmount);

    }
}
