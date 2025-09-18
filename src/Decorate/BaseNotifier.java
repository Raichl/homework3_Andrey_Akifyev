package Decorate;
//стандартная реализация без обертки
public class BaseNotifier implements BaseDecorInterface {
    //логика отправки по email
    private void sendEmail(String message){
        System.out.println("отправка по email: "+ message);
    }

    @Override
    public void send(String message) {
        sendEmail(message);
    }

    @Override
    public String getDescription() {
        return "отправка по Email";
    }
}
