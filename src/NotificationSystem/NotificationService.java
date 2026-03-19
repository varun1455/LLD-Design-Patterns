package NotificationSystem;

import NotificationSystem.ChannelStrategy.NotificationChannelStrategy;
import NotificationSystem.ContentStrategy.NotificationContentFactory;
import NotificationSystem.ContentStrategy.NotificationContentStrategy;

import java.util.List;

public class NotificationService {

    private List<NotificationChannelStrategy> strategies;

    public NotificationService(List<NotificationChannelStrategy> strategies){
        this.strategies = strategies;
    }
    public void sendNotification(String eventType, User user){

        NotificationContentStrategy selectedContentStrategy = NotificationContentFactory.selectContentStrategy(eventType);
        String message = selectedContentStrategy.Content();
        for(NotificationChannelStrategy strategy:strategies){
            strategy.send(message, user);
        }
    }
}
