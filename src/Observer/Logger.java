package Observer;

import StrategyANDfactory.Event;

public class Logger {
    public void log(Event event) {
        System.out.println("[LOG] Processed event " + event.getId() + " type " + event.getType());
    }
}