package NotificationSystem.ContentStrategy;

public class OrderReturnStrategy implements NotificationContentStrategy{
    @Override
    public String Content() {
        return "YOUR ORDER OF PRESSURE COOKER OF SIZE 3L HAS BEEN INITIATED FOR RETURN ";
    }
}
