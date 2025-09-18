package Proxy;
//класс реального сервиса с задержками имитирующие подключение
public class RealService implements MessageService{

    public RealService(){
        System.out.println("RealService: Установка соединения...");
        simulateDelay(2000);
        System.out.println("RealService: Соединение установлено");
    }
//имитация задержки подключения
    private void simulateDelay(long time){
        try {
            Thread.sleep(time);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void sendMessage(String recipient, String message) {
       System.out.println("RealService идет отправка сообщения");
        simulateDelay(300);
        System.out.println("RealService: сообщение отправлено");
    }

}
