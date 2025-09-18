package Decorate;
//пример использования
public class Example {
    public static void main(String[] args) {
        String test = "Тестовое сообщение";

        //базовая отправка по Email
        BaseDecorInterface email = new BaseNotifier();
        email.send(test);
        System.out.println(email.getDescription());
        System.out.println("=".repeat(50));

        //добавляем отправку по смс
        BaseDecorInterface sms = new SmsNotifier(email);
        sms.send(test);
        System.out.println(sms.getDescription());
        System.out.println("=".repeat(50));

        //добавляем отправку по мессенджеру
        BaseDecorInterface messenger = new MessengerNotifier(sms);
        messenger.send(test);
        System.out.println(messenger.getDescription());
        System.out.println("=".repeat(50));

        // пример отправки сразу везде
        BaseDecorInterface all = new MessengerNotifier(new SmsNotifier(new BaseNotifier()));
        all.send(test);
        System.out.println(all.getDescription());
    }
}
