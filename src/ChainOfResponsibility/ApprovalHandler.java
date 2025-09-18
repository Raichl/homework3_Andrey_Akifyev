package ChainOfResponsibility;
//абстрактный класс для всех обработчиков
public abstract class ApprovalHandler {
    protected ApprovalHandler nextHandler;
    protected String title;

    ApprovalHandler(String title){
        this.title = title;
    }
    //задаем следующий этап обработки
    public ApprovalHandler setNext(ApprovalHandler next){
        this.nextHandler = next;
        return next;//для удобства записи
    }

    //проверка запроса
    public void procRequest(VacationResponse request){
        if (canApproved(request)){
            approved(request);//разрешение
        } else if (nextHandler != null) {//передача дальше
            System.out.printf("%s не может утвердить передача запроса %s\n",title,nextHandler.title);
            nextHandler.procRequest(request);
        }else {//отклонение
            reject(request);
        }
    }

    //сообщение при разрешении
    protected void approved(VacationResponse request){
        System.out.printf("отпуск %s на %d дней утвержден %s \n",request.getEmployerName(),request.getDays(),this.title);
    }
    //сообщение при отклонении

    protected void reject(VacationResponse request){
        System.out.printf("отпуск %s на %d дней отклонен %s\n",request.getEmployerName(),request.getDays(),this.title);
    }
    //метод проверки
    protected abstract boolean canApproved(VacationResponse request);

}
