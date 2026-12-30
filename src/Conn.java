import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * JDBC connection helper for the University Management System.
 *
 * Configuration lookup order:
 *   1. Environment variables: DB_URL, DB_USER, DB_PASSWORD
 *   2. Local file: config.properties (in the working directory, gitignored)
 *   3. Local defaults: jdbc:mysql://localhost:3306/lms, user=root, password=""
 */
public class Conn implements AutoCloseable {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/lms?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    public Connection c;
    public Statement s;

    public Conn() throws SQLException {
        Properties props = loadConfig();

        String url = resolveSetting("DB_URL", props, "db.url", DEFAULT_URL);
        String user = resolveSetting("DB_USER", props, "db.user", DEFAULT_USER);
        String password = resolveSetting("DB_PASSWORD", props, "db.password", DEFAULT_PASSWORD);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL JDBC Driver not found. Ensure lib/mysql-connector-java-8.0.28.jar is on the classpath.", e);
        }

        c = DriverManager.getConnection(url, user, password);
        s = c.createStatement();
    }

    public PreparedStatement prepareStatement(String sql) throws SQLException {
        return c.prepareStatement(sql);
    }

    @Override
    public void close() {
        try {
            if (s != null && !s.isClosed()) {
                s.close();
            }
        } catch (SQLException ignored) {
        }
        try {
            if (c != null && !c.isClosed()) {
                c.close();
            }
        } catch (SQLException ignored) {
        }
    }

    private static Properties loadConfig() {
        Properties props = new Properties();
        try (InputStream in = new FileInputStream("config.properties")) {
            props.load(in);
        } catch (IOException ignored) {
            // Optional local config file; fall back to env vars or defaults.
        }
        return props;
    }

    private static String resolveSetting(String envKey, Properties props, String propKey, String defaultValue) {
        String envVal = System.getenv(envKey);
        if (envVal != null) {
            return envVal;
        }
        String propVal = props.getProperty(propKey);
        if (propVal != null) {
            return propVal;
        }
        return defaultValue;
    }

    public static String friendlyError(Exception e) {
        String msg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
        return "Database error: " + msg
            + "\n\nPlease verify MySQL is running, sql/schema.sql has been imported,"
            + "\nand config.properties (or DB_URL/DB_USER/DB_PASSWORD env vars) is configured.";
    }

    public static void main(String[] args) {
        try (Conn conn = new Conn()) {
            String dbProduct = conn.c.getMetaData().getDatabaseProductName();
            System.out.println("Database connection established successfully (" + dbProduct + ").");
        } catch (SQLException e) {
            System.err.println(friendlyError(e));
        }
    }
}
