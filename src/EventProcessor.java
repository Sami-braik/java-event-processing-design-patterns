import Decorator.DataTransformer;
import Decorator.TransformerFactory;
import Observer.Dashboard;
import Observer.EventPublisher;
import Observer.Logger;
import StrategyANDfactory.Event;
import StrategyANDfactory.EventStrategyFactory;
import StrategyANDfactory.EventTypeStrategy;

public class EventProcessor implements EventProcessorService {

    private final Database database;
    private final EventStrategyFactory strategyFactory;
    private final EventPublisher publisher;
    private final TransformerFactory transformerFactory;

    public EventProcessor(Database database,
                          EventStrategyFactory strategyFactory,
                          EventPublisher publisher,
                          TransformerFactory transformerFactory) {
        this.database = database;
        this.strategyFactory = strategyFactory;
        this.publisher = publisher;
        this.transformerFactory = transformerFactory;
    }

    @Override
    public void process(Event e) {

        if (e.getPayload() == null || e.getPayload().isEmpty()) {
            System.out.println("Invalid event");
            return;
        }

        DataTransformer pipeline = transformerFactory.build(e);
        String data = pipeline.transform(e, e.getPayload());

        e.setId(System.currentTimeMillis() + "-" + Math.abs(data.hashCode()));
        database.save(e.getId(), data);

        EventTypeStrategy strategy = strategyFactory.getStrategy(e.getType());
        strategy.EventHandler(e, data);

        publisher.notifyObservers(e, data);
    }
}

