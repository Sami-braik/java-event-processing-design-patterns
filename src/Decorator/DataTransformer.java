package Decorator;
import StrategyANDfactory.Event;

public interface DataTransformer {
    String transform(Event e, String input);
}
