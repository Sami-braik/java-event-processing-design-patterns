package Prototype;

import StrategyANDfactory.Event;

import java.util.HashMap;
import java.util.Map;

public class EventPrototypeRegistry {

    private final Map<String, Prototype> registry = new HashMap<>();

    public void register(String key, Prototype prototype) {
        registry.put(key, prototype);
    }

    public Event create(String key, String payload) {
        Prototype proto = registry.get(key);
        if (proto == null) {
            throw new IllegalArgumentException("No prototype found for key: " + key);
        }

        Event e = (Event) proto.copy();  // cast
        e.setPayload(payload);
        return e;
    }
}

