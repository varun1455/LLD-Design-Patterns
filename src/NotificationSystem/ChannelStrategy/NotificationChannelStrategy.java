package NotificationSystem.ChannelStrategy;

import NotificationSystem.User;

public interface NotificationChannelStrategy {
    public void send(String message, User user);
}
