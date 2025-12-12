package Connection;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {

    private final List<Connection> available = new ArrayList<>();

    public ConnectionPool(int poolSize) {
        for (int i = 1; i <= poolSize; i++) {
            available.add(new DbConnection(i));
        }
    }

    public Connection acquire() {
        if (available.isEmpty()) {
            throw new IllegalStateException("No available connections in the pool");
        }
        return available.remove(available.size() - 1);
    }

    public void release(Connection c) {
        if (c != null) {
            available.add(c);
        }
    }
}
