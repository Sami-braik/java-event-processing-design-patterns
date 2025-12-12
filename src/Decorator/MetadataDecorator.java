package Decorator;

import StrategyANDfactory.Event;

public class MetadataDecorator extends TransformerDecorator {

    public MetadataDecorator(DataTransformer next) {
        super(next);
    }

    @Override
    public String transform(Event e, String input) {
        String data = next.transform(e, input);
        return "META(" + e.getMetadata() + ")::" + data;
    }
}
