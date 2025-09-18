package Decorate;
//добавляем возможность отправлять сообщения по смс
public class SmsNotifier extends NotifierDecorator {

    SmsNotifier(BaseDecorInterface wrappedNotifier) {
        super(wrappedNotifier);
    }

    private void sendSms(String message){
        System.out.println("отправка по SMS сообщения: "+ message);
    }
    @Override
    public void send(String message) {
        super.send(message);
        sendSms(message);
    }

    @Override
    public String getDescription() {
        return  super.getDescription() + " + SMS";
    }
}
