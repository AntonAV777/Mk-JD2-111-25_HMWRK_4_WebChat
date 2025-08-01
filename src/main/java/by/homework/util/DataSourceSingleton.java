package by.homework.util;

import com.mchange.v2.c3p0.ComboPooledDataSource;

import javax.sql.DataSource;
import java.beans.PropertyVetoException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DataSourceSingleton {

    private static DataSourceSingleton instance;
    private ComboPooledDataSource cpds;

    private DataSourceSingleton() {
        Properties props = loadProperties("database.properties");
        initializeConnectionPool(props);
    }

    public static synchronized DataSourceSingleton getInstance() {
        if (instance == null) {
            instance = new DataSourceSingleton();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return cpds.getConnection();
    }

    public DataSource getDataSource() {
        return cpds;
    }

    public static void closeDataSource() {
        if (instance != null && instance.cpds != null) {
            instance.cpds.close();
            System.out.println("c3p0 connection pool closed (static method).");
        }
    }

    private Properties loadProperties(String resourceName) {
        Properties props = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (input == null) {
                String msg = "Файл " + resourceName + " не найден в classpath.";
                System.err.println(msg);
                throw new IOException(msg);
            }
            props.load(input);
        } catch (IOException e) {
            System.err.println("Ошибка загрузки свойств из " + resourceName + ": " + e.getMessage());
            throw new RuntimeException("Не удалось загрузить свойства подключения к БД", e);
        }
        return props;
    }

    private void initializeConnectionPool(Properties props) {
        try {
            cpds = new ComboPooledDataSource();

            cpds.setDriverClass(props.getProperty("db.driver"));
            cpds.setJdbcUrl(props.getProperty("db.url"));
            cpds.setUser(props.getProperty("db.username"));
            cpds.setPassword(props.getProperty("db.password"));

            cpds.setMinPoolSize(5);
            cpds.setAcquireIncrement(5);
            cpds.setMaxPoolSize(20);
            cpds.setMaxStatements(100);
            cpds.setMaxIdleTime(300);
            cpds.setCheckoutTimeout(3000);
            cpds.setUnreturnedConnectionTimeout(600);
            cpds.setDebugUnreturnedConnectionStackTraces(true);
        } catch (PropertyVetoException e) {
            System.err.printf("Ошибка инициализации пула соединений: %s%n", e.getMessage());
            throw new RuntimeException("Не удалось инициализировать пул соединений", e);
        }
    }
}