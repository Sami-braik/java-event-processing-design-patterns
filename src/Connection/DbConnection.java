package Connection;

public class DbConnection implements Connection {

    private final int id;

    public DbConnection(int id) {
        this.id = id;
    }

    @Override
    public void save(String id, String data) {
        System.out.println("[DB] (conn#" + this.id + ") Saved " + id + ":" + data);
    }
}
