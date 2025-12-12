package StrategyANDfactory;

public class SystemEventStrategy implements EventTypeStrategy {
    @Override
    public void EventHandler(Event event, String processedData) {
        System.out.println("[SYSTEM] system audit log " + event.getId());
    }
}