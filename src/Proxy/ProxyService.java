package Proxy;

public class ProxyService implements MessageService{
    private RealService realService;
    private final String autorizedUser;

    public ProxyService(String autorizedUser) {
        this.autorizedUser = autorizedUser;
        System.out.println("ProxyService: Прокси создан для пользователя " + autorizedUser);
    }
    //метод валидации
    private void checkAccess(){
        if (!"admin".equals(autorizedUser)){
            throw new SecurityException("ошибка доступа");
        }
    }
    //создание реального сервиса только по запросу
    private RealService getRealService(){
        if (realService == null){
            this.realService = new RealService();
        }
        return realService;
    }

    //валидация до создания реального сервиса
    @Override
    public void sendMessage(String recipient, String message) {
        checkAccess();

        if (message == null || message.trim().isEmpty()){
            throw new IllegalStateException("сообщение не может быть пустое");
        } else if (recipient == null || recipient.trim().isEmpty()) {
            throw new IllegalStateException("получатель не может быть пустым");
        }
        System.out.println("ProxyService: Валидация успешна");

        getRealService().sendMessage(recipient,message);

        System.out.println("ProxyService: сообщение отправлено");

    }
    //пример использования
    public static void main(String[] args) {
        ProxyService admin = new ProxyService("admin");
        ProxyService inValid = new ProxyService("user");

        admin.sendMessage("user2","hello");//рабочий вариант
        //inValid.sendMessage("user2","hello");//вариант с ошибкой валидации
    }
}
