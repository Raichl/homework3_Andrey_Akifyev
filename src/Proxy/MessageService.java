package Proxy;
//объявляем контракт сервиса сообщений
public interface MessageService {
    void sendMessage(String recipient,String message);

}
