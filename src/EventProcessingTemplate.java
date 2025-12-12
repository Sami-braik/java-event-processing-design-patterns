import StrategyANDfactory.Event;

public abstract class EventProcessingTemplate implements EventProcessorService {

    @Override
    public final void process(Event e) {

        if (!validate(e)) {
            onInvalidEvent(e);
            return;
        }

        String data = transform(e);

        e.setId(generateId(data));

        persist(e, data);

        typeSpecificStep(e, data);

        notifyObservers(e, data);
    }

    protected boolean validate(Event e) {
        return e != null && e.getPayload() != null && !e.getPayload().isEmpty();
    }

    protected void onInvalidEvent(Event e) {
        System.out.println("Invalid event");
    }

    protected String generateId(String data) {
        return System.currentTimeMillis() + "-" + Math.abs(data.hashCode());
    }
    protected abstract String transform(Event e);
    protected abstract void persist(Event e, String data);
    protected abstract void typeSpecificStep(Event e, String data);
    protected abstract void notifyObservers(Event e, String data);
}
