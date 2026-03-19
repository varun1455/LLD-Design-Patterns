package NotificationSystem;

import NotificationSystem.ChannelStrategy.EmailNotificationChannel;
import NotificationSystem.ChannelStrategy.SMSNotificationChannel;
import NotificationSystem.ChannelStrategy.WhatsappNotificationChannel;

import java.util.*;

public class EcommerceNotificationClient {
    public static void main(String[] args) {

        User user1 = new User("abc@example.com", "bob", "8822334455");
        User user2 = new User("efg@example.com", "tom", "7733119944");

        NotificationService service = new NotificationService(
                List.of(new EmailNotificationChannel(), new SMSNotificationChannel(), new WhatsappNotificationChannel())
        );

        Map<Integer, String> options = new LinkedHashMap<>();
        options.put(1, "ORDER_PLACED");
        options.put(2, "ORDER_SHIPPED");
        options.put(3, "ORDER_DELIVERED");
        options.put(4, "ORDER_RETURN");
        System.out.println("Select Your Activity type :");
        for(Map.Entry<Integer, String>m:options.entrySet()){
            System.out.println(m.getKey() +". " + m.getValue());
        }

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        if (!options.containsKey(choice)) {
            System.out.println("Invalid choice");
            return;
        }

        String selectedKey = options.get(choice);


        service.sendNotification(selectedKey,user2);

    }
}
