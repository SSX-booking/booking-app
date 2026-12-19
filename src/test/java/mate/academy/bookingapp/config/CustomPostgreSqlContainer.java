package mate.academy.bookingapp.config;

import org.testcontainers.containers.PostgreSQLContainer;

public class CustomPostgreSqlContainer extends PostgreSQLContainer<CustomPostgreSqlContainer> {
    private static final String DB_IMAGE = "postgres:8";

    private static CustomPostgreSqlContainer postgresqlContainer;

    private CustomPostgreSqlContainer() {
        super(DB_IMAGE);
    }

    public static synchronized CustomPostgreSqlContainer getInstance() {
        if (postgresqlContainer == null) {
            postgresqlContainer = new CustomPostgreSqlContainer();
        }
        return postgresqlContainer;
    }

    @Override
    public void start() {
        super.start();
        System.setProperty("TEST_DB_URL", postgresqlContainer.getJdbcUrl());
        System.setProperty("TEST_DB_USERNAME", postgresqlContainer.getUsername());
        System.setProperty("TEST_DB_PASSWORD", postgresqlContainer.getPassword());
    }

    @Override
    public void stop() {
    }
}
