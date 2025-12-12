import Connection.Connection;
import Connection.ConnectionPool;

public class Database {

    private final ConnectionPool pool;

    public Database(ConnectionPool pool) {
        this.pool = pool;
    }

    public void save(String id, String data) {
        Connection c = pool.acquire();
        try {
            c.save(id, data);
        } finally {
            pool.release(c);
        }
    }
}
