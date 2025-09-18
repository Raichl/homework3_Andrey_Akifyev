package ChainOfResponsibility;
//обработчик менеджер
public class ManagerHandler extends ApprovalHandler{
    private final int maxDays = 10;

    ManagerHandler(String title) {
        super(title);
    }

    @Override
    protected boolean canApproved(VacationResponse request) {
        return request.getDays() <= maxDays;
    }


}
