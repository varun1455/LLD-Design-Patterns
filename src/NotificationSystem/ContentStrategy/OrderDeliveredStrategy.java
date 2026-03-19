package NotificationSystem.ContentStrategy;

public class OrderDeliveredStrategy implements NotificationContentStrategy{
    @Override
    public String Content() {
        return "YOUR ORDER OF DENIM JACKET SIZE L HAS BEEN DELIVERED TO YOUR ADDRESS";
    }
}
