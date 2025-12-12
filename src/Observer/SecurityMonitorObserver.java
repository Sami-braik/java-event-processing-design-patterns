package Observer;

import StrategyANDfactory.Event;

public class SecurityMonitorObserver implements EventObserver {

    private final SecurityMonitor monitor;

    public SecurityMonitorObserver(SecurityMonitor monitor) {
        this.monitor = monitor;
    }

    @Override
    public void onEventProcessed(Event event, String processedData) {
        if ("SECURITY".equals(event.getType())) {
            monitor.alert(event);
        }
    }
}
