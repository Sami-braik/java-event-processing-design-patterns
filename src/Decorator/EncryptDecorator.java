package Decorator;

import StrategyANDfactory.Event;

public class EncryptDecorator extends TransformerDecorator {

    public EncryptDecorator(DataTransformer next) {
        super(next);
    }

    @Override
    public String transform(Event e, String input) {
        String data = next.transform(e, input);
        return "ENC(" + data + ")";
    }
}

