package Decorate;
//контракт на наличие описания и метода отправки
public interface BaseDecorInterface {
    void send(String message);
    String getDescription();
}
