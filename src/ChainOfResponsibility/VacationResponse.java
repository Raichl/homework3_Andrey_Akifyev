package ChainOfResponsibility;
//класс запроса который будем обрабатывать
public class VacationResponse {
    private final String employerName;
    private final int days;

    VacationResponse(String name, int days){
        this.days = days;
        this.employerName = name;
    }

    public int getDays() {
        return days;
    }

    public String getEmployerName() {
        return employerName;
    }

    @Override
    public String toString() {
        return String.format("Запрос на отпуск от %s на %d дней",employerName,days);
    }
}
