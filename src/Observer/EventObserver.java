package Observer;

import StrategyANDfactory.Event;

public interface EventObserver {
    void onEventProcessed(Event event, String processedData);
}
