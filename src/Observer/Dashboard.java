package Observer;

import StrategyANDfactory.Event;

public class Dashboard {
    public void updateMetrics(Event e) {
        System.out.println(String.format("[Observer.Dashboard] metrics updated for %s, payload: %s", e.getId() , e.getPayload()));
    }
}
