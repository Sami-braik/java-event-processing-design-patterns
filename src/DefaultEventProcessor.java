import Decorator.DataTransformer;
import Decorator.TransformerFactory;
import Observer.EventPublisher;
import StrategyANDfactory.Event;
import StrategyANDfactory.EventStrategyFactory;
import StrategyANDfactory.EventTypeStrategy;

public class DefaultEventProcessor extends EventProcessingTemplate {

    private final Database database;
    private final EventStrategyFactory strategyFactory;
    private final EventPublisher publisher;
    private final TransformerFactory transformerFactory;

    public DefaultEventProcessor(Database database,
                                 EventStrategyFactory strategyFactory,
                                 EventPublisher publisher,
                                 TransformerFactory transformerFactory) {
        this.database = database;
        this.strategyFactory = strategyFactory;
        this.publisher = publisher;
        this.transformerFactory = transformerFactory;
    }

    @Override
    protected String transform(Event e) {
        DataTransformer pipeline = transformerFactory.build(e);
        return pipeline.transform(e, e.getPayload());
    }

    @Override
    protected void persist(Event e, String data) {
        database.save(e.getId(), data);
    }

    @Override
    protected void typeSpecificStep(Event e, String data) {
        EventTypeStrategy strategy = strategyFactory.getStrategy(e.getType());
        strategy.EventHandler(e, data);
    }

    @Override
    protected void notifyObservers(Event e, String data) {
        publisher.notifyObservers(e, data);
    }
}

