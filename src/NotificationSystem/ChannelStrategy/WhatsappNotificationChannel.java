package NotificationSystem.ChannelStrategy;

import NotificationSystem.User;

public class WhatsappNotificationChannel implements NotificationChannelStrategy{
    @Override
    public void send(String message, User user) {
        System.out.println( "Whatsapp send to " + user.getUserName() + " : " + message );
    }
}
