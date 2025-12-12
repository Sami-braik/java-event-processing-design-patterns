package Observer;

import StrategyANDfactory.Event;

import java.util.ArrayList;
import java.util.List;

public class EventPublisher {

    private final List<EventObserver> observers = new ArrayList<>();

    public void addObserver(EventObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(Event event, String processedData) {
        for (EventObserver o : observers) {
            o.onEventProcessed(event, processedData);
        }
    }
}
