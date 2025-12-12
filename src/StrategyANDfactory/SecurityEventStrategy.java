package StrategyANDfactory;

public class SecurityEventStrategy implements EventTypeStrategy {
    @Override
    public void EventHandler(Event event, String processedData) {
        System.out.println("[SECURITY] extra analysis for " + event.getId());
        System.out.println("[SecurityMonitor] alert for " + event.getId());
    }
}