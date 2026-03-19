package NotificationSystem.ChannelStrategy;

import NotificationSystem.User;

public class SMSNotificationChannel implements NotificationChannelStrategy{
    @Override
    public void send(String message, User user) {
        System.out.println( "SMS Sent to " + user.getPhoneNumber()  + ": " +  message);
    }
}
