import StrategyANDfactory.Event;

public class EventProcessorProxy implements EventProcessorService {

    private final EventProcessorService realProcessor;

    public EventProcessorProxy(EventProcessorService realProcessor) {
        this.realProcessor = realProcessor;
    }

    @Override
    public void process(Event e) {

        if (e == null) {
            System.out.println("[Proxy] blocked: event is null");
            return;
        }

        if ("SECURITY".equals(e.getType())) {
            System.out.println("[Proxy] SECURITY event detected (extra control)");
        }

        long start = System.currentTimeMillis();

        realProcessor.process(e);

        long end = System.currentTimeMillis();
        System.out.println("[Proxy] process took " + (end - start) + " ms");
    }
}
