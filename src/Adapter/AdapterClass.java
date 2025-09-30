package Adapter;

public class AdapterClass implements InterfaceClassic {
    //объект который нужно адаптировать
    private OldClass oldClassObj;
    //оборачиваем класс который нужно адаптировать в конструктор
    public AdapterClass(OldClass old){
        this.oldClassObj = old;
    }

    //реализуем новую логику получения данных используя старый метод
    @Override
    public String getData() {
        return oldClassObj.getLegacyData().toUpperCase(); //тут реализуется логика конвертация данных под нужный формат
    }

    public static void main(String[] args) {
        OldClass old = new OldClass();
        AdapterClass adapter = new AdapterClass(old);
        System.out.println(old.getLegacyData());
        System.out.println(adapter.getData());
    }
}
