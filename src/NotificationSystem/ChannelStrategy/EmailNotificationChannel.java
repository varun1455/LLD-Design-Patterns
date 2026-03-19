package NotificationSystem.ChannelStrategy;

import NotificationSystem.User;

public class EmailNotificationChannel implements NotificationChannelStrategy{
    @Override
    public void send(String message, User user) {

        System.out.println( "Email Sent to " + user.getEmail() + " : " + message);
    }
}
