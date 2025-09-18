package Strategy;
//класс реализующий оплату криптой
public class CryptoPayment implements InterfacePayment{
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void paymentProcess(double amount) {
        System.out.println("paid " + amount + " by crypto");
    }
}
