package StrategyANDfactory;

public class UserEventStrategy implements EventTypeStrategy {
    @Override
    public void EventHandler(Event event, String processedData) {
        System.out.println("[USER] user-specific step for " + event.getId());
    }
}