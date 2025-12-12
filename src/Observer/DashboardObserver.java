package Observer;

import StrategyANDfactory.Event;

public class DashboardObserver implements EventObserver {

    private final Dashboard dashboard;

    public DashboardObserver(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    @Override
    public void onEventProcessed(Event event, String processedData) {
        dashboard.updateMetrics(event);
    }
}