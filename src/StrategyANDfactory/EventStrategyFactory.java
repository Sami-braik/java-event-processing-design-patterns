package StrategyANDfactory;

public class EventStrategyFactory {
    public EventTypeStrategy getStrategy(String type) {
        if (type == null) throw new UnsupportedOperationException("Please enter exist type");

        if (type.equals("USER")) {
            return new UserEventStrategy();
        } else if (type.equals("SECURITY")) {
            return new SecurityEventStrategy();
        } else if (type.equals("SYSTEM")) {
            return new SystemEventStrategy();
        } else {
            throw new UnsupportedOperationException("Please enter exist type");
        }
    }
}
