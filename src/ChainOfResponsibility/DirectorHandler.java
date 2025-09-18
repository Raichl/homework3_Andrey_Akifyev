package ChainOfResponsibility;
//обработчик директор
public class DirectorHandler extends ApprovalHandler{
    private final int maxDays = 60;

    DirectorHandler(String title) {
        super(title);
    }

    @Override
    protected boolean canApproved(VacationResponse request) {
        return request.getDays() <= maxDays;
    }



}
