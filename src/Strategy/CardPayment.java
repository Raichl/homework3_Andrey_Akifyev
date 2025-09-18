package Strategy;
// класс реализующий оплату картой
public class CardPayment implements InterfacePayment{
    private String number;
    private String cvv;
    CardPayment(String number, String cvv){
        this.number = number;
        this.cvv = cvv;
    }
    @Override
    public void paymentProcess(double amount) {
        System.out.println("paid " + amount + " by credit card");
    }
}
