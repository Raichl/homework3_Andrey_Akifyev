package ChainOfResponsibility;
//обработчик головной менеджер
public class HeadManagerHandler extends ApprovalHandler {
    private final int maxDays = 30;

    HeadManagerHandler(String title) {
        super(title);
    }

    @Override
    protected boolean canApproved(VacationResponse request) {
        return request.getDays() <= maxDays;
    }
}
