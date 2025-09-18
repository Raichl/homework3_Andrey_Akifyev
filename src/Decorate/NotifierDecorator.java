package Decorate;
//абстрактная обертка - декоратор подцепляющая все методы обернутых объектов
public abstract class NotifierDecorator implements BaseDecorInterface{
    protected BaseDecorInterface wrappedNotifier;
    //конструктор - обертка
    public NotifierDecorator(BaseDecorInterface wrappedNotifier){
        this.wrappedNotifier = wrappedNotifier;
    }

    @Override
    public void send(String message) {
        wrappedNotifier.send(message);
    }

    @Override
    public String getDescription() {
        return wrappedNotifier.getDescription();
    }
}
