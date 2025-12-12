package Observer;

import StrategyANDfactory.Event;

public class LoggerObserver implements EventObserver {

    private final Observer.Logger logger;

    public LoggerObserver(Observer.Logger logger) {
        this.logger = logger;
    }

    @Override
    public void onEventProcessed(Event event, String processedData) {
        logger.log(event);
    }
}

