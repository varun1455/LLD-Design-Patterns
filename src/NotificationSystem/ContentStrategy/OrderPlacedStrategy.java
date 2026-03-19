package NotificationSystem.ContentStrategy;

public class OrderPlacedStrategy implements NotificationContentStrategy{
    @Override
    public String Content() {
        return "YOU HAVE PLACED AN ORDER OF BLACK COLOR CARGO TROUSER OF SIZE L OF 10$";
    }
}
