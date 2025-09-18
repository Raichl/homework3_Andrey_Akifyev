package ChainOfResponsibility;

public class Example {
    public static void main(String[] args) {

        //создание запросов
        VacationResponse[] responses = {
                new VacationResponse("Misha", 20),
                new VacationResponse("Pasha", 3),
                new VacationResponse("Grisha", 50),
                new VacationResponse("Makar", 120),
        };
        //создание цепочки(можно реализовать фабрикой при необходимости)
        //создание этапов обработки
        ApprovalHandler manager = new ManagerHandler("Manager");
        ApprovalHandler headManager = new HeadManagerHandler("Head manager");
        ApprovalHandler director = new DirectorHandler("Director");
        //создание цепочки
        manager.setNext(headManager)
                .setNext(director);
        //прогоняем запросы по цепочке
        for (VacationResponse respons : responses) {
            manager.procRequest(respons);
            System.out.println("=".repeat(50));
        }
    }
}
