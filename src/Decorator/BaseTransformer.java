package Decorator;

import StrategyANDfactory.Event;

public class BaseTransformer implements DataTransformer {
    @Override
    public String transform(Event e, String input) {
        return input;
    }
}
