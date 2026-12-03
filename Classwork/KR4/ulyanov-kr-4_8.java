class Ulyanov4_8 {
    public static void main(String[] args) throws Exception {
        Connection connection;
        while ((connection = ConnectionManager.getConnection()) != null) {
            System.out.println("З'єднання " + connection.id);
        }
        System.out.println("З'єднання закінчилися.");
    }

    static class ConnectionManager {
        private static final Connection[] CONNECTIONS = {
            new Connection(1), new Connection(2), new Connection(3)
        };
        private static int index;

        static Connection getConnection() {
            if (index >= CONNECTIONS.length) {
                return null;
            }
            Connection connection = CONNECTIONS[index];
            CONNECTIONS[index++] = null;
            return connection;
        }
    }

    static final class Connection {
        private final int id;

        private Connection(int id) {
            this.id = id;
        }
    }
}
