package NotificationSystem.ContentStrategy;

public class OrderShippedStrategy implements NotificationContentStrategy {

    @Override
    public String Content() {
        return "YOUR ORDER OVERSIZED T-SHIRT OF SIZE M HAS BEEN SHIPPED WE WILL DELIVERED IT SOON";
    }
}
