package Adapter;
//клас который необходимо адаптировать
public class OldClass implements InterfaceClassic{

    @Override
    public String getData() {
        return "data In Format One";
    }
}
