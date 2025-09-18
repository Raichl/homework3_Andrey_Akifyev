package Strategy;
//класс реализующий оплату по СПБ
public class SBPPayment implements InterfacePayment{
    private String spbToken;

    public SBPPayment(String spbToken){
        this.spbToken = spbToken;
    }
    @Override
    public void paymentProcess(double amount) {
        System.out.println("paid " + amount + " by SPB system");
    }
}
