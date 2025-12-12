package Observer;

import StrategyANDfactory.Event;

public class SecurityMonitor {
    public void alert(Event event) {
        System.out.println("[SecurityMonitor] alert for " + event.getId());
    }
}
