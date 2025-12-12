package Decorator;

import StrategyANDfactory.Event;

public class CompressDecorator extends TransformerDecorator {

    public CompressDecorator(DataTransformer next) {
        super(next);
    }

    @Override
    public String transform(Event e, String input) {
        String data = next.transform(e, input);
        return "CMP(" + data + ")";
    }
}

