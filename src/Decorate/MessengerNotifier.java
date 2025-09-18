package Decorate;
//добавляем отправку в мессенджер
public class MessengerNotifier extends NotifierDecorator{

    public MessengerNotifier(BaseDecorInterface wrappedNotifier) {
        super(wrappedNotifier);
    }

    private void sendToMessenger(String message){
        System.out.println("отправка в мессенджер сообщения: "+ message);
    }

    @Override
    public void send(String message) {
        super.send(message);
        sendToMessenger(message);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + в мессенджер";
    }
}
