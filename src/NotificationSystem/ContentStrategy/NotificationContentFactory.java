package NotificationSystem.ContentStrategy;

public class NotificationContentFactory {
    public static NotificationContentStrategy selectContentStrategy(String eventType){

        if(eventType == null) throw new NullPointerException("EventType does not exist");
        return switch (eventType.toUpperCase()) {
            case "ORDER_DELIVERED" -> new OrderDeliveredStrategy();
            case "ORDER_PLACED" -> new OrderPlacedStrategy();
            case "ORDER_SHIPPED" -> new OrderShippedStrategy();
            case "ORDER_RETURN" -> new OrderReturnStrategy();
            default -> throw new IllegalArgumentException("Invalid Event type");
        };
    }
}
