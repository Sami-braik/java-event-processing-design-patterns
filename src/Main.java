import Connection.ConnectionPool;
import Decorator.TransformerFactory;
import Observer.*;
import StrategyANDfactory.Event;
import StrategyANDfactory.EventStrategyFactory;
import Prototype.EventPrototypeRegistry;

public class Main {
    public static void main(String[] args) {

        EventPublisher publisher = new EventPublisher();
        publisher.addObserver(new LoggerObserver(new Logger()));
        publisher.addObserver(new DashboardObserver(new Dashboard()));
        publisher.addObserver(new SecurityMonitorObserver(new SecurityMonitor()));

        ConnectionPool pool = new ConnectionPool(2);
        Database db = new Database(pool);

        EventProcessorService real = new DefaultEventProcessor(
                db,
                new EventStrategyFactory(),
                publisher,
                new TransformerFactory()
        );
        EventProcessorService processor = new EventProcessorProxy(real);

        EventPrototypeRegistry registry = new EventPrototypeRegistry();

        Event userProto = new Event("USER", "");
        userProto.setEncrypt(true);
        userProto.setAddMetadata(true);
        userProto.setMetadata("u=default");
        registry.register("USER_DEFAULT", userProto);

        Event securityProto = new Event("SECURITY", "");
        securityProto.setCompress(true);
        registry.register("SECURITY_DEFAULT", securityProto);

        Event e1 = registry.create("USER_DEFAULT", "user-click");
        e1.setMetadata("u=42");
        processor.process(e1);

        Event e2 = registry.create("SECURITY_DEFAULT", "failed-login");
        processor.process(e2);
    }
}
